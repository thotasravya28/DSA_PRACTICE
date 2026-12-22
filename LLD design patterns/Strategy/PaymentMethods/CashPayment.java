package Strategy.PaymentMethods;

import Strategy.PaymentStrategy;

public class CashPayment implements PaymentStrategy{

    @Override
    public void processPayment(int amount) {
        // Logic for processing cash payment
        System.out.println("Processing cash payment of amount: " + amount);
    }
    
}
