package campuscafe.web;

import campuscafe.history.HistoryRecorder;
import campuscafe.menu.CafeItem;
import campuscafe.menu.Menu;
import campuscafe.order.Order;
import campuscafe.order.OrderBuilder;
import campuscafe.order.OrderStatus;
import campuscafe.payment.CardPayment;
import campuscafe.payment.CashPayment;
import campuscafe.payment.Checkout;
import campuscafe.payment.PaymentMethod;
import campuscafe.payment.PaymentResult;
import jakarta.servlet.http.HttpSession;
import java.security.Principal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Handles the New Order page (Builder + Decorator) and the Payment page (Strategy).
// While the user works on an order, the OrderBuilder is kept in the browser session.
@Controller
public class OrderController {
    private final CafeStore store;

    public OrderController(CafeStore store) {
        this.store = store;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/order";
    }

    // ===== New Order page =====

    @GetMapping("/order")
    public String orderPage(HttpSession session, Model model) {
        Menu menu = store.getMenu();
        List<String> addOnLabels = new ArrayList<>();
        Map<String, Double> addOnPrices = new LinkedHashMap<>();
        for (int choice = 1; choice <= menu.getItems().size(); choice++) {
            List<String> labels = new ArrayList<>();
            for (String addOn : menu.addOnsFor(choice)) {
                labels.add(String.format("%s +%.2f", addOn.toLowerCase(), menu.addOnPrice(addOn)));
                addOnPrices.put(addOn, menu.addOnPrice(addOn));
            }
            addOnLabels.add(String.join(", ", labels));
        }
        model.addAttribute("menuItems", menu.getItems());
        model.addAttribute("addOnLabels", addOnLabels);
        model.addAttribute("addOnPrices", addOnPrices);
        model.addAttribute("draft", getBuilder(session));
        model.addAttribute("maxTable", OrderBuilder.MAX_TABLE);
        model.addAttribute("maxNameLength", OrderBuilder.MAX_NAME_LENGTH);

        CafeItem currentItem = (CafeItem) session.getAttribute("currentItem");
        model.addAttribute("currentItem", currentItem);
        if (currentItem != null) {
            int choice = (Integer) session.getAttribute("currentChoice");
            model.addAttribute("currentAddOns", menu.addOnsFor(choice));
        }
        model.addAttribute("page", "order");
        return "order";
    }

    // Builder: save the order details in the draft.
    @PostMapping("/order/details")
    public String saveDetails(@RequestParam(name = "customerName", defaultValue = "") String customerName,
                              @RequestParam(name = "orderType", required = false) String orderType,
                              @RequestParam(name = "tableNumber", required = false) Integer tableNumber,
                              @RequestParam(name = "note", defaultValue = "") String note,
                              HttpSession session, RedirectAttributes flash) {
        OrderBuilder builder = getBuilder(session);
        builder.customer(customerName).note(note);
        session.removeAttribute("pendingOrder");   // edited details must be confirmed again
        if ("DINE_IN".equals(orderType)) {
            builder.dineIn(tableNumber == null ? 0 : tableNumber);
        } else if ("TAKEAWAY".equals(orderType)) {
            builder.takeaway();
        }
        flash.addFlashAttribute("notes", List.of("Order details saved."));
        return "redirect:/order";
    }

    // Decorator: start a new item with no add-ons.
    @PostMapping("/order/item")
    public String startItem(@RequestParam(name = "itemChoice") int itemChoice, HttpSession session, RedirectAttributes flash) {
        CafeItem item = store.getMenu().createItem(itemChoice);
        session.setAttribute("currentItem", item);
        session.setAttribute("currentChoice", itemChoice);
        flash.addFlashAttribute("notes", List.of(String.format(
                "%s selected (%.2f SAR). Add extras, then add it to the order.",
                item.getDescription(), item.getPrice())));
        return "redirect:/order";
    }

    // Decorator: wrap the current item with one more add-on.
    @PostMapping("/order/addon")
    public String addAddOn(@RequestParam(name = "addOn") String addOn, HttpSession session, RedirectAttributes flash) {
        CafeItem item = (CafeItem) session.getAttribute("currentItem");
        if (item == null) {
            return "redirect:/order";
        }
        int choice = (Integer) session.getAttribute("currentChoice");
        if (!Arrays.asList(store.getMenu().addOnsFor(choice)).contains(addOn)) {
            flash.addFlashAttribute("error", addOn + " is not available for this item.");
            return "redirect:/order";
        }
        CafeItem wrapped = store.getMenu().addAddOn(item, addOn);
        session.setAttribute("currentItem", wrapped);
        flash.addFlashAttribute("notes", List.of(String.format(
                "%s added: %s (%.2f SAR)", addOn, wrapped.getDescription(), wrapped.getPrice())));
        return "redirect:/order";
    }

    // Builder: add the finished item to the draft.
    @PostMapping("/order/item/add")
    public String addItemToOrder(HttpSession session, RedirectAttributes flash) {
        CafeItem item = (CafeItem) session.getAttribute("currentItem");
        if (item != null) {
            OrderBuilder builder = getBuilder(session);
            builder.addItem(item);
            session.removeAttribute("pendingOrder");   // changed items invalidate the previous payment snapshot
            clearCurrentItem(session);
            flash.addFlashAttribute("notes", List.of("Added to the order: " + item.getDescription()
                    + " (" + builder.getItems().size() + " item(s) so far)."));
        }
        return "redirect:/order";
    }

    // Builder: remove one item from the draft.
    @PostMapping("/order/item/remove")
    public String removeItem(@RequestParam(name = "index") int index, HttpSession session, RedirectAttributes flash) {
        CafeItem removed = getBuilder(session).removeItem(index);
        if (removed != null) {
            session.removeAttribute("pendingOrder");   // changed items invalidate the previous payment snapshot
            flash.addFlashAttribute("notes", List.of("Removed from the order: " + removed.getDescription()));
        }
        return "redirect:/order";
    }

    @PostMapping("/order/item/cancel")
    public String cancelItem(HttpSession session) {
        clearCurrentItem(session);
        return "redirect:/order";
    }

    // Builder: build() checks the details and creates the Order, or lists what is missing.
    @PostMapping("/order/confirm")
    public String confirmOrder(HttpSession session, RedirectAttributes flash) {
        session.removeAttribute("pendingOrder");   // never keep an older order if validation fails
        try {
            Order order = getBuilder(session).build();
            session.setAttribute("pendingOrder", order);
            flash.addFlashAttribute("notes", List.of(
                    "Order #" + order.getNumber() + " is ready for payment."));
            return "redirect:/payment";
        } catch (IllegalStateException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/order";
        }
    }

    @PostMapping("/order/reset")
    public String resetOrder(HttpSession session) {
        session.removeAttribute("builder");
        session.removeAttribute("pendingOrder");
        clearCurrentItem(session);
        return "redirect:/order";
    }

    // ===== Payment page =====

    @GetMapping("/payment")
    public String paymentPage(HttpSession session, Model model) {
        Order order = (Order) session.getAttribute("pendingOrder");
        if (order == null) {
            return "redirect:/order";
        }
        model.addAttribute("order", order);
        model.addAttribute("page", "payment");
        return "payment";
    }

    // Strategy: create the chosen payment strategy and let Checkout use it.
    // Observer: after a successful payment, register the screens and the history recorder,
    // then place the order.
    @PostMapping("/payment")
    public String pay(@RequestParam(name = "method", required = false) String method,
                      @RequestParam(name = "cashGiven", required = false) Double cashGiven,
                      @RequestParam(name = "testCard", defaultValue = "approved") String testCard,
                      HttpSession session, Principal principal, RedirectAttributes flash) {
        Order order = (Order) session.getAttribute("pendingOrder");
        if (order == null) {
            return "redirect:/order";
        }

        PaymentMethod chosen;
        if ("CASH".equals(method)) {
            chosen = new CashPayment(cashGiven == null ? 0 : cashGiven);
        } else if ("CARD".equals(method)) {
            chosen = new CardPayment("approved".equals(testCard));
        } else {
            flash.addFlashAttribute("error", "Please choose cash or card.");
            return "redirect:/payment";
        }

        Checkout checkout = store.getCheckout();
        checkout.setPaymentMethod(chosen);
        PaymentResult result = checkout.payFor(order);
        if (!result.isSuccess()) {
            flash.addFlashAttribute("error", result.getMessage());
            return "redirect:/payment";
        }

        order.addListener(store.getKitchenScreen());
        order.addListener(store.getCustomerScreen());
        order.addListener(new HistoryRecorder(store.getHistory(), principal.getName(), chosen.getName()));
        store.addOrder(order);
        order.setStatus(OrderStatus.PLACED);   // both screens are notified here

        session.removeAttribute("builder");
        session.removeAttribute("pendingOrder");
        flash.addFlashAttribute("notes", List.of(
                "Order #" + order.getNumber() + " placed. " + result.getMessage() + " It is saved in My orders."));
        return "redirect:/orders";
    }

    @PostMapping("/payment/cancel")
    public String cancelPayment(HttpSession session) {
        session.removeAttribute("pendingOrder");   // the draft is kept, so the order can be edited
        return "redirect:/order";
    }

    // ===== Helpers =====

    private OrderBuilder getBuilder(HttpSession session) {
        OrderBuilder builder = (OrderBuilder) session.getAttribute("builder");
        if (builder == null) {
            builder = new OrderBuilder();
            session.setAttribute("builder", builder);
        }
        return builder;
    }

    private void clearCurrentItem(HttpSession session) {
        session.removeAttribute("currentItem");
        session.removeAttribute("currentChoice");
    }
}
