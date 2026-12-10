package campuscafe.menu;

// Decorator pattern - Decorator role.
// An add-on IS a CafeItem and also HAS a CafeItem (the item it wraps).
public abstract class AddOn implements CafeItem {
    protected final CafeItem item;

    protected AddOn(CafeItem item) {
        this.item = item;
    }
}
