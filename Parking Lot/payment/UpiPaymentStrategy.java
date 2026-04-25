package payment;

public class UpiPaymentStrategy implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("UPI amount paid : " + amount);
        return true;
    }
}
