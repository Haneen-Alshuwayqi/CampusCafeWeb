package campuscafe.notify;

import campuscafe.order.Order;

// Observer pattern - Observer role.
// The order calls this method on every listener when its status changes.
// The order is passed in, and each listener reads what it needs from it.
public interface OrderListener {
    void onStatusChanged(Order order);
}
