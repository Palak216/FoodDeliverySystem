package payment;

public class CashPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {

        System.out.println("=================================");
        System.out.println("Payment Method : Cash on Delivery");
        System.out.println("Amount to Pay  : Rs. " + amount);
        System.out.println("Order Placed Successfully!");
        System.out.println("=================================");

    }
}