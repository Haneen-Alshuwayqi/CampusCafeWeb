package campuscafe.menu;

// Decorator pattern - Concrete Decorator.
public class ExtraShot extends AddOn {
    public static final double PRICE = 4.00;

    public ExtraShot(CafeItem item) {
        super(item);
    }

    @Override
    public String getDescription() {
        return item.getDescription() + " + extra shot";
    }

    @Override
    public double getPrice() {
        return item.getPrice() + PRICE;
    }
}
