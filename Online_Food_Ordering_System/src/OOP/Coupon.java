package OOP;

public class Coupon {
         final String code;
         final double discountPercent;
         boolean active = true;

         Coupon(String code, double discountPercent) {
            this.code = code.trim().toUpperCase();
            this.discountPercent = discountPercent;
        }
         String getCode() { return code; }
         double getDiscountPercent() { return discountPercent; }
         boolean isActive() { return active; }
        @Override
        public String toString() {
            return code + " (" + discountPercent + "% off, "
                    + (active ? "active" : "inactive") + ")";
        }
    }
