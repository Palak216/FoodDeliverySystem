package payment;

public class UPIPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("=================================");
        System.out.println("Payment Method : UPI");
        System.out.println("Amount Paid    : Rs. " + amount);
        System.out.println("Payment Successful!");
        System.out.println("=================================");

    }
}