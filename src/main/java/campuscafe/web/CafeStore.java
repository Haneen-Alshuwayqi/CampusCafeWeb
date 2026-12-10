package campuscafe.web;

import campuscafe.history.OrderHistoryRepository;
import campuscafe.menu.Menu;
import campuscafe.notify.CustomerScreen;
import campuscafe.notify.KitchenScreen;
import campuscafe.order.Order;
import campuscafe.payment.Checkout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

// Keeps the cafe's shared objects while the app runs. Today's orders and the screens are
// kept in memory; paid orders are also saved in the database through OrderHistoryRepository.
// Spring creates one CafeStore and gives it to the controllers.
@Component
public class CafeStore {
    private final Menu menu = new Menu();
    private final Checkout checkout = new Checkout();
    private final KitchenScreen kitchenScreen = new KitchenScreen();
    private final CustomerScreen customerScreen = new CustomerScreen();
    private final List<Order> orders = new ArrayList<>();
    private final OrderHistoryRepository history;

    public CafeStore(OrderHistoryRepository history) {
        this.history = history;
        Order.continueNumberingAfter(history.findLastOrderNumber());
    }

    public Menu getMenu() { return menu; }
    public Checkout getCheckout() { return checkout; }
    public KitchenScreen getKitchenScreen() { return kitchenScreen; }
    public CustomerScreen getCustomerScreen() { return customerScreen; }
    public List<Order> getOrders() { return orders; }
    public OrderHistoryRepository getHistory() { return history; }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public Order findOrder(int number) {
        for (Order order : orders) {
            if (order.getNumber() == number) {
                return order;
            }
        }
        return null;
    }
}
