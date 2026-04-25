package payment;

public class CashPaymentStrategy implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("Cash amount paid : " + amount);
        return true;
    }
}
