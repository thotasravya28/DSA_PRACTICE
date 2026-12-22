package Strategy.PaymentMethods;

import Strategy.PaymentStrategy;

public class CreditPayment implements PaymentStrategy {

    @Override
    public void processPayment(int amount) {
        // Logic for processing credit payment
        System.out.println("Processing credit payment of amount: " + amount);
    }
    
}
