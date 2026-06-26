package payment;

public class CardPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("=================================");
        System.out.println("Payment Method : Card");
        System.out.println("Amount Paid    : Rs. " + amount);
        System.out.println("Payment Successful!");
        System.out.println("=================================");

    }
}