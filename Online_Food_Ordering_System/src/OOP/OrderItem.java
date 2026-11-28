package OOP;

public class OrderItem {
         final MenuItem menuItem;
         final int quantity;
         final double unitPrice;
         OrderItem(MenuItem menuItem, int quantity, double unitPrice) {
            this.menuItem = menuItem;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }
    }
