package Strategy;

public class Main {
    public static void main(String[] args) {


        PaymentStrategy cashPayment = new Strategy.PaymentMethods.CashPayment();
        PaymentStrategy creditPayment = new Strategy.PaymentMethods.CreditPayment();
        PaymentStrategy upiPayment = new Strategy.PaymentMethods.UpiPayment();
        
        
        PaymentProcessor paymentProcessor = new PaymentProcessor(cashPayment, 100);



        // Process cash payment
        paymentProcessor.processPayment();

        // Process credit payment
        paymentProcessor.setPaymentStrategy(creditPayment);
        paymentProcessor.processPayment();

        // Process UPI payment
        paymentProcessor.setPaymentStrategy(upiPayment);
        paymentProcessor.processPayment();
    }
}

// main
// payment procwessor
// payment strategy
// payment method  - cah/upi -> original logic


