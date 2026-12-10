package campuscafe.history;

import campuscafe.menu.CafeItem;
import campuscafe.order.Order;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

// Saves and reads paid orders in the local H2 database (table order_history).
@Repository
public class OrderHistoryRepository {
    private final JdbcTemplate jdbc;

    public OrderHistoryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void insert(Order order, String username, String paymentMethod) {
        List<String> names = new ArrayList<>();
        for (CafeItem item : order.getItems()) {
            names.add(item.getDescription());
        }
        jdbc.update("INSERT INTO order_history (order_number, username, customer_name, place, items, "
                + "total, payment_method, status, placed_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                order.getNumber(), username, order.getCustomerName(), order.getPlace(),
                String.join("; ", names), order.getTotal(), paymentMethod,
                order.getStatus().name(), Timestamp.valueOf(LocalDateTime.now()));
    }

    public void updateStatus(int orderNumber, String status) {
        jdbc.update("UPDATE order_history SET status = ? WHERE order_number = ?", status, orderNumber);
    }

    // Newest order first.
    public List<OrderRecord> findByUsername(String username) {
        return jdbc.query("SELECT order_number, customer_name, place, items, total, payment_method, "
                + "status, placed_at FROM order_history WHERE username = ? ORDER BY id DESC",
                (rs, rowNum) -> new OrderRecord(
                        rs.getInt("order_number"),
                        rs.getString("customer_name"),
                        rs.getString("place"),
                        rs.getString("items"),
                        rs.getDouble("total"),
                        rs.getString("payment_method"),
                        rs.getString("status"),
                        rs.getTimestamp("placed_at").toLocalDateTime()),
                username);
    }

    // The highest saved order number, or 0 when nothing is saved yet.
    public int findLastOrderNumber() {
        Integer last = jdbc.queryForObject("SELECT MAX(order_number) FROM order_history", Integer.class);
        return last == null ? 0 : last;
    }
}
