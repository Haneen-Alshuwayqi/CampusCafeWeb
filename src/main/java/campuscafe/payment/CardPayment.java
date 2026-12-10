package campuscafe.payment;

// Strategy pattern - Concrete Strategy.
// Simulated with a test card: no card number is asked for or stored.
public class CardPayment implements PaymentMethod {
    private final boolean testCardApproved;

    public CardPayment(boolean testCardApproved) {
        this.testCardApproved = testCardApproved;
    }

    @Override
    public String getName() {
        return "Card";
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!testCardApproved) {
            return new PaymentResult(false, "Test card declined. Please choose another payment.");
        }
        return new PaymentResult(true, String.format("Test card approved: %.2f SAR charged (simulated).", amount));
    }
}
