package campuscafe.history;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

// A saved copy of one paid order, read back from the database for the My orders page.
public class OrderRecord {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final int orderNumber;
    private final String customerName;
    private final String place;
    private final String items;
    private final double total;
    private final String paymentMethod;
    private final String status;
    private final LocalDateTime placedAt;

    public OrderRecord(int orderNumber, String customerName, String place, String items,
                       double total, String paymentMethod, String status, LocalDateTime placedAt) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.place = place;
        this.items = items;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.placedAt = placedAt;
    }

    public int getOrderNumber() { return orderNumber; }
    public String getCustomerName() { return customerName; }
    public String getPlace() { return place; }
    public double getTotal() { return total; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }

    public List<String> getItemList() {
        return Arrays.asList(items.split("; "));
    }

    public String getPlacedAtText() {
        return placedAt.format(FORMAT);
    }
}
