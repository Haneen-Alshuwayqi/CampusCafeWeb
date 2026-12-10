package campuscafe.order;

import campuscafe.menu.CafeItem;
import campuscafe.notify.OrderListener;
import campuscafe.notify.StatusNotifier;
import java.util.ArrayList;
import java.util.List;

// Builder pattern - Product role (created only by OrderBuilder.build()).
// Observer pattern - Concrete Subject (tells its listeners when the status changes).
// The order details never change after build(); only the status changes.
public class Order implements StatusNotifier {
    private static int nextNumber = 1;

    private final int number;
    private final String customerName;
    private final OrderType type;
    private final int tableNumber;
    private final String note;
    private final List<CafeItem> items;

    private OrderStatus status = OrderStatus.NEW;
    private final List<OrderListener> listeners = new ArrayList<>();

    // Package-private: client code must go through OrderBuilder.
    Order(OrderBuilder builder) {
        this.number = nextNumber++;
        this.customerName = builder.customerName.trim();
        this.type = builder.type;
        this.tableNumber = builder.tableNumber;
        this.note = builder.note;
        this.items = List.copyOf(builder.items);
    }

    // Called once at startup so new order numbers continue after the saved history.
    public static void continueNumberingAfter(int lastNumber) {
        if (lastNumber >= nextNumber) {
            nextNumber = lastNumber + 1;
        }
    }

    // ----- Observer: subject methods -----

    @Override
    public void addListener(OrderListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(OrderListener listener) {
        listeners.remove(listener);
    }

    public void setStatus(OrderStatus newStatus) {
        this.status = newStatus;
        notifyListeners();   // change the state first, then notify
    }

    @Override
    public void notifyListeners() {
        for (OrderListener listener : listeners) {
            listener.onStatusChanged(this);
        }
    }

    // ----- Getters -----

    public int getNumber() { return number; }
    public String getCustomerName() { return customerName; }
    public OrderType getType() { return type; }
    public int getTableNumber() { return tableNumber; }
    public String getNote() { return note; }
    public List<CafeItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }

    public double getTotal() {
        double total = 0;
        for (CafeItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public String getPlace() {
        return type == OrderType.DINE_IN ? "Dine-in, table " + tableNumber : "Takeaway";
    }

    // The status the order moves to next, or null when it is completed.
    public OrderStatus getNextStatus() {
        return status.next();
    }
}
