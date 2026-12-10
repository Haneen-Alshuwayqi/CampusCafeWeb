package campuscafe.order;

public enum OrderStatus {
    NEW, PLACED, PREPARING, READY, COMPLETED;

    // The status that comes after this one, or null if the order is finished.
    public OrderStatus next() {
        switch (this) {
            case NEW:       return PLACED;
            case PLACED:    return PREPARING;
            case PREPARING: return READY;
            case READY:     return COMPLETED;
            default:        return null;
        }
    }
}
