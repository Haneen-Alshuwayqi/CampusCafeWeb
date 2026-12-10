package campuscafe.menu;

// Decorator pattern - Concrete Component (a plain item with no add-ons).
public class Coffee implements CafeItem {

    @Override
    public String getDescription() {
        return "Coffee";
    }

    @Override
    public double getPrice() {
        return 12.00;
    }
}
