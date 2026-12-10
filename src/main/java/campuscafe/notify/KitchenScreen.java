package campuscafe.notify;

import campuscafe.menu.CafeItem;
import campuscafe.order.Order;
import campuscafe.order.OrderStatus;
import java.util.ArrayList;
import java.util.List;

// Observer pattern - Concrete Observer.
// Shows the staff what to prepare. The Orders page displays its messages.
public class KitchenScreen implements OrderListener {
    private final List<String> messages = new ArrayList<>();

    @Override
    public void onStatusChanged(Order order) {
        if (order.getStatus() == OrderStatus.PLACED) {
            List<String> names = new ArrayList<>();
            for (CafeItem item : order.getItems()) {
                names.add(item.getDescription());
            }
            String text = "New order #" + order.getNumber() + " (" + order.getPlace() + "): "
                    + String.join("; ", names);
            if (!order.getNote().isBlank()) {
                text += ". Note: " + order.getNote();
            }
            messages.add(0, text);
        } else {
            messages.add(0, "Order #" + order.getNumber() + " is now " + order.getStatus());
        }
    }

    // Newest message first.
    public List<String> getMessages() {
        return messages;
    }
}
