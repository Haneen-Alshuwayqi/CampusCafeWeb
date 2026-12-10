package campuscafe.payment;

// Strategy pattern - Strategy role.
// Each payment method is a separate, swappable class.
public interface PaymentMethod {
    String getName();

    // Simulation only: no real payment service is contacted.
    PaymentResult pay(double amount);
}
