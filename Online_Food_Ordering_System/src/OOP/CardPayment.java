package OOP;

public class CardPayment implements PaymentMethod {
         final String cardNumber;
         CardPayment(String cardNumber) { this.cardNumber = cardNumber; }
        @Override
        public boolean pay(double amount) {
            if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
                System.out.println("Card payment failed: card number must have 16 digits.");
                return false;
            }
            System.out.printf("Card **** **** **** %s charged Rs.%.2f.%n",
                    cardNumber.substring(12), amount);
            return true;
        }
        @Override
        public String getMethodName() { return "CARD"; }
    }
