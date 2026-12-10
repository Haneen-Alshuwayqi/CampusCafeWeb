package campuscafe.notify;

// Observer pattern - Subject role.
// Something whose status listeners can follow. Order is the concrete subject.
public interface StatusNotifier {
    void addListener(OrderListener listener);

    void removeListener(OrderListener listener);

    void notifyListeners();
}
