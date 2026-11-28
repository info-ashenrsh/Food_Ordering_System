package OOP;

public class CartItem {
         final MenuItem menuItem;
         int quantity;
         CartItem(MenuItem menuItem, int quantity) {
            this.menuItem = menuItem;
            this.quantity = quantity;
        }
         double getTotal() { return menuItem.getPrice() * quantity; }
    }
