package campuscafe.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Helper for a list of items. The total and the item text were written in several places before;
// now they are written once here.
public final class ItemList {
    // Separates the items when they are saved as one text in the database.
    public static final String SEPARATOR = "; ";

    private ItemList() {
    }

    public static double total(List<CafeItem> items) {
        double total = 0;
        for (CafeItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Example: "Coffee + extra shot; Tea"
    public static String describe(List<CafeItem> items) {
        List<String> names = new ArrayList<>();
        for (CafeItem item : items) {
            names.add(item.getDescription());
        }
        return String.join(SEPARATOR, names);
    }

    // The opposite of describe(): the saved text back to a list of item texts.
    public static List<String> split(String text) {
        return Arrays.asList(text.split(SEPARATOR));
    }
}
