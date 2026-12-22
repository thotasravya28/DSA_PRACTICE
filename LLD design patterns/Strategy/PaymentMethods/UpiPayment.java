package Strategy.PaymentMethods;

import Strategy.PaymentStrategy;

public class UpiPayment implements PaymentStrategy {
    
    @Override
    public void processPayment(int amount) {
        // Logic for processing UPI payment
        System.out.println("Processing UPI payment of amount: " + amount);
    }


    
}
