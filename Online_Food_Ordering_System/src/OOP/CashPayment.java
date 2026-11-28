package OOP;

public class CashPayment implements PaymentMethod {
        @Override
        public boolean pay(double amount) {
            System.out.printf("Cash payment of Rs.%.2f accepted.%n", amount);
            return true;
        }
        @Override
        public String getMethodName() { return "CASH"; }
    }
