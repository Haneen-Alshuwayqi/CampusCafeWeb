package campuscafe.menu;

import java.util.ArrayList;
import java.util.List;

// The cafe's fixed menu. Creates plain items and wraps them with add-ons.
public class Menu {

    // Plain items in menu order (choice 1, 2, 3), used to show the menu.
    public List<CafeItem> getItems() {
        List<CafeItem> items = new ArrayList<>();
        for (int choice = 1; choice <= 3; choice++) {
            items.add(createItem(choice));
        }
        return items;
    }

    public CafeItem createItem(int choice) {
        switch (choice) {
            case 1: return new Coffee();
            case 2: return new Tea();
            case 3: return new Sandwich();
            default: throw new IllegalArgumentException("No menu item " + choice);
        }
    }

    // Which add-ons make sense for each menu item.
    public String[] addOnsFor(int choice) {
        switch (choice) {
            case 1: return new String[] {"Extra milk", "Extra shot"};
            case 2: return new String[] {"Extra milk"};
            case 3: return new String[] {"Cheese"};
            default: return new String[0];
        }
    }

    public double addOnPrice(String addOnName) {
        switch (addOnName) {
            case "Extra milk": return ExtraMilk.PRICE;
            case "Extra shot": return ExtraShot.PRICE;
            case "Cheese":     return Cheese.PRICE;
            default: throw new IllegalArgumentException("Unknown add-on " + addOnName);
        }
    }

    // Wraps the item with one more add-on and returns the wrapped item.
    public CafeItem addAddOn(CafeItem item, String addOnName) {
        switch (addOnName) {
            case "Extra milk": return new ExtraMilk(item);
            case "Extra shot": return new ExtraShot(item);
            case "Cheese":     return new Cheese(item);
            default: throw new IllegalArgumentException("Unknown add-on " + addOnName);
        }
    }
}
