package campuscafe.order;

import campuscafe.menu.CafeItem;
import campuscafe.menu.ItemList;
import java.util.ArrayList;
import java.util.List;

// Builder pattern - Builder role.
// Collects the order details step by step, in any order,
// and only creates the Order in build() after checking the details.
public class OrderBuilder {
    // Package-private so the Order constructor can read them.
    String customerName;
    OrderType type;
    int tableNumber;
    String note = "";
    final List<CafeItem> items = new ArrayList<>();

    public static final int MAX_TABLE = 20;
    // The database column customer_name holds at most 100 characters.
    public static final int MAX_NAME_LENGTH = 100;

    public OrderBuilder customer(String name) {
        this.customerName = name;
        return this;
    }

    public OrderBuilder dineIn(int tableNumber) {
        this.type = OrderType.DINE_IN;
        this.tableNumber = tableNumber;
        return this;
    }

    public OrderBuilder takeaway() {
        this.type = OrderType.TAKEAWAY;
        this.tableNumber = 0;
        return this;
    }

    public OrderBuilder addItem(CafeItem item) {
        items.add(item);
        return this;
    }

    // Removes the item at this position and returns it, or returns null if there is no such item.
    public CafeItem removeItem(int index) {
        if (index < 0 || index >= items.size()) {
            return null;
        }
        return items.remove(index);
    }

    public OrderBuilder note(String note) {
        this.note = note;
        return this;
    }

    // Getters so the order page can show the draft before it is built.
    public String getCustomerName() { return customerName; }
    public OrderType getType() { return type; }
    public int getTableNumber() { return tableNumber; }
    public String getNote() { return note; }
    public List<CafeItem> getItems() { return List.copyOf(items); }

    public double getTotal() {
        return ItemList.total(items);
    }

    public Order build() {
        List<String> missing = new ArrayList<>();
        if (customerName == null || customerName.isBlank()) {
            missing.add("customer name");
        }
        if (type == null) {
            missing.add("dine-in or takeaway");
        }
        if (type == OrderType.DINE_IN && (tableNumber < 1 || tableNumber > MAX_TABLE)) {
            missing.add("a table number between 1 and " + MAX_TABLE);
        }
        if (items.isEmpty()) {
            missing.add("at least one item");
        }
        if (!missing.isEmpty()) {
            throw new IllegalStateException("Order is missing: " + String.join(", ", missing));
        }
        if (customerName.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalStateException("Customer name must be at most " + MAX_NAME_LENGTH + " characters.");
        }
        return new Order(this);
    }
}
