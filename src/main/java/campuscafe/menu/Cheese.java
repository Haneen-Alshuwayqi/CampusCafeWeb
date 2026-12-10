package campuscafe.menu;

// Decorator pattern - Concrete Decorator.
public class Cheese extends AddOn {
    public static final double PRICE = 3.00;

    public Cheese(CafeItem item) {
        super(item);
    }

    @Override
    public String getDescription() {
        return item.getDescription() + " + cheese";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + PRICE;
    }
}
