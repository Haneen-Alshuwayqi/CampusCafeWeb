package campuscafe.menu;

// Decorator pattern - Concrete Decorator.
public class ExtraMilk extends AddOn {
    public static final double PRICE = 2.00;

    public ExtraMilk(CafeItem item) {
        super(item);
    }

    @Override
    public String getDescription() {
        return item.getDescription() + " + extra milk";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + PRICE;
    }
}
