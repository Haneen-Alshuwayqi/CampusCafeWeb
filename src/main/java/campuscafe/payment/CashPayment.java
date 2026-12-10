package campuscafe.payment;

// Strategy pattern - Concrete Strategy.
public class CashPayment implements PaymentMethod {
    private final double cashGiven;

    public CashPayment(double cashGiven) {
        this.cashGiven = cashGiven;
    }

    @Override
    public String getName() {
        return "Cash";
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!Double.isFinite(cashGiven) || cashGiven < 0) {
            return new PaymentResult(false, "Please enter a valid, non-negative cash amount.");
        }
        if (cashGiven < amount) {
            return new PaymentResult(false, String.format(
                    "Not enough cash: %.2f SAR given, %.2f SAR needed.", cashGiven, amount));
        }
        return new PaymentResult(true, String.format(
                "Cash received: %.2f SAR. Change: %.2f SAR.", cashGiven, cashGiven - amount));
    }
}
