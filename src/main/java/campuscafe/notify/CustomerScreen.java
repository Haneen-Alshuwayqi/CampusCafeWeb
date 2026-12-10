package campuscafe.notify;

import campuscafe.order.Order;
import campuscafe.order.OrderType;
import java.util.ArrayList;
import java.util.List;

// Observer pattern - Concrete Observer.
// The screen customers watch while they wait. The Orders page displays its messages.
public class CustomerScreen implements OrderListener {
    private final List<String> messages = new ArrayList<>();

    @Override
    public void onStatusChanged(Order order) {
        String name = order.getCustomerName();
        int number = order.getNumber();
        String text;
        switch (order.getStatus()) {
            case PLACED:
                text = "Thank you " + name + ", order #" + number + " is received.";
                break;
            case PREPARING:
                text = "Order #" + number + " is being prepared.";
                break;
            case READY:
                if (order.getType() == OrderType.TAKEAWAY) {
                    text = name + ", order #" + number + " is READY at the counter!";
                } else {
                    text = name + ", order #" + number + " is READY and on its way to table "
                            + order.getTableNumber() + ".";
                }
                break;
            case COMPLETED:
                text = "Order #" + number + " completed. Enjoy!";
                break;
            default:
                return;
        }
        messages.add(0, text);
    }

    // Newest message first.
    public List<String> getMessages() {
        return messages;
    }
}
