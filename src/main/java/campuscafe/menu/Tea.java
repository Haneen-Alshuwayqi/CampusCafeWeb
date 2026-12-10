package campuscafe.menu;

// Decorator pattern - Concrete Component (a plain item with no add-ons).
public class Tea implements CafeItem {

    @Override
    public String getDescription() {
        return "Tea";
    }

    @Override
    public double getPrice() {
        return 8.00;
    }
}
