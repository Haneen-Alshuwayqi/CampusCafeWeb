package campuscafe.payment;

import campuscafe.order.Order;

// Strategy pattern - Context role.
// Checkout does not know how cash or card work; it delegates to the chosen PaymentMethod.
public class Checkout {
    private PaymentMethod paymentMethod;

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public PaymentResult payFor(Order order) {
        if (paymentMethod == null) {
            return new PaymentResult(false, "Please choose a payment method first.");
        }
        return paymentMethod.pay(order.getTotal());
    }
}
