package OOP;

public class Payment {
         final int paymentID;
         final Order order;
         final double amount;
         String method = "-";
         String status = "PENDING";
         Payment(int id, Order order) {
            paymentID = id;
            this.order = order;
            amount = order.getTotal();
        }
         boolean process(PaymentMethod paymentMethod) {
            method = paymentMethod.getMethodName();
            status = paymentMethod.pay(amount) ? "PAID" : "FAILED";
            return "PAID".equals(status);
        }
         void refund() {
            if ("PAID".equals(status)) {
                status = "REFUNDED";
                System.out.printf("Payment #%d refunded: Rs.%.2f%n", paymentID, amount);
            }
        }
         Order getOrder() { return order; }
         String getMethod() { return method; }
         String getStatus() { return status; }
    }
