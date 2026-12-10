package campuscafe.menu;

// Decorator pattern - Component role.
// Every menu item, plain or with add-ons, is used through this interface.
public interface CafeItem {
    String getDescription();
    double getPrice();
}
