package Strategy;


public class PaymentProcessor {

    PaymentStrategy paymentStrategy;

        public PaymentProcessor(PaymentStrategy paymentStrategy, int amount) {
            this.paymentStrategy = paymentStrategy;
        }

        // Process payment using the current strategy
        public void processPayment() {
            paymentStrategy.processPayment(0); // Delegate the payment processing to the strategy
        }

        // Dynamically change payment strategy at runtime
        public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
            this.paymentStrategy = paymentStrategy;
        }
    
}

