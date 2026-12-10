package campuscafe.history;

import campuscafe.notify.OrderListener;
import campuscafe.order.Order;
import campuscafe.order.OrderStatus;

// Observer pattern - Concrete Observer.
// Saves the order in the database when it is placed, then keeps the saved status up to date.
// One recorder is created for each order, so it knows who placed it and how it was paid.
public class HistoryRecorder implements OrderListener {
    private final OrderHistoryRepository repository;
    private final String username;
    private final String paymentMethod;

    public HistoryRecorder(OrderHistoryRepository repository, String username, String paymentMethod) {
        this.repository = repository;
        this.username = username;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public void onStatusChanged(Order order) {
        if (order.getStatus() == OrderStatus.PLACED) {
            repository.insert(order, username, paymentMethod);
        } else {
            repository.updateStatus(order.getNumber(), order.getStatus().name());
        }
    }
}
