package campuscafe.menu;

// Decorator pattern - Concrete Component (a plain item with no add-ons).
public class Sandwich implements CafeItem {

    @Override
    public String getDescription() {
        return "Chicken sandwich";
    }

    @Override
    public double getPrice() {
        return 18.00;
    }
}
