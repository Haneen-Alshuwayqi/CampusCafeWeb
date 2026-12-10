package campuscafe.web;

import campuscafe.order.Order;
import campuscafe.order.OrderStatus;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Handles the Orders page: the order list, the Next status button,
// and the kitchen and customer screens (Observer).
@Controller
public class StatusController {
    private final CafeStore store;

    public StatusController(CafeStore store) {
        this.store = store;
    }

    @GetMapping("/orders")
    public String ordersPage(Model model) {
        model.addAttribute("orders", store.getOrders());
        model.addAttribute("kitchenMessages", store.getKitchenScreen().getMessages());
        model.addAttribute("customerMessages", store.getCustomerScreen().getMessages());
        model.addAttribute("page", "orders");
        return "orders";
    }

    // Observer: changing the status makes the order notify its listeners.
    @PostMapping("/orders/{number}/next")
    public String nextStatus(@PathVariable("number") int number, RedirectAttributes flash) {
        Order order = store.findOrder(number);
        if (order == null) {
            flash.addFlashAttribute("error", "Order #" + number + " was not found.");
            return "redirect:/orders";
        }
        OrderStatus next = order.getNextStatus();
        if (next == null) {
            flash.addFlashAttribute("error", "Order #" + number + " is already completed.");
            return "redirect:/orders";
        }

        order.setStatus(next);   // both screens are notified here

        if (next == OrderStatus.COMPLETED) {
            order.removeListener(store.getKitchenScreen());   // the kitchen is done with this order
        }
        flash.addFlashAttribute("notes", List.of("Order #" + number + " is now " + next + "."));
        return "redirect:/orders";
    }
}
