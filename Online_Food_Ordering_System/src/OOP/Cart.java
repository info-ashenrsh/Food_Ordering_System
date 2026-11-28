package OOP;

import java.util.ArrayList;
import java.util.List;

public class Cart {
         final Customer customer;
         final List<CartItem> items = new ArrayList<>();
         Coupon coupon;

         Cart(Customer customer) { this.customer = customer; }
         boolean addItem(MenuItem item, int quantity) {
            if (item == null) {
                System.out.println("Item not found.");
                return false;
            }
            if (quantity <= 0) {
                System.out.println("Quantity must be at least 1.");
                return false;
            }
            CartItem existing = findItem(item.getItemID());
            int totalQuantity = quantity + (existing == null ? 0 : existing.quantity);
            if (totalQuantity > item.getStockQuantity()) {
                System.out.println("Not enough stock. Available: " + item.getStockQuantity());
                return false;
            }
            if (existing == null) items.add(new CartItem(item, quantity));
            else existing.quantity = totalQuantity;
            return true;
        }
         CartItem findItem(int id) {
            for (CartItem item : items)
                if (item.menuItem.getItemID() == id) return item;
            return null;
        }
         boolean updateItem(int id, int quantity) {
            CartItem item = findItem(id);
            if (item == null) return false;
            if (quantity <= 0) return removeItem(id);
            if (quantity > item.menuItem.getStockQuantity()) {
                System.out.println("Not enough stock. Available: "
                        + item.menuItem.getStockQuantity());
                return false;
            }
            item.quantity = quantity;
            return true;
        }
         boolean removeItem(int id) {
            CartItem item = findItem(id);
            return item != null && items.remove(item);
        }
         boolean applyCoupon(Coupon coupon) {
            if (coupon == null || !coupon.isActive()) return false;
            this.coupon = coupon;
            return true;
        }
         double getSubtotal() {
            double subtotal = 0;
            for (CartItem item : items) subtotal += item.getTotal();
            return subtotal;
        }
         double getDiscount() {
            return coupon == null ? 0
                    : getSubtotal() * coupon.getDiscountPercent() / 100.0;
        }
         double getTotal() { return getSubtotal() - getDiscount(); }
         boolean isEmpty() { return items.isEmpty(); }
         void clear() {
            items.clear();
            coupon = null;
        }
         void displayCart() {
            if (isEmpty()) {
                System.out.println("Your cart is empty.");
                return;
            }
            System.out.println("---- Your Cart ----");
            for (CartItem item : items) {
                System.out.printf("%-4d %-22s %2d x Rs.%8.2f = Rs.%9.2f%n",
                        item.menuItem.getItemID(), item.menuItem.getName(), item.quantity,
                        item.menuItem.getPrice(), item.getTotal());
            }
            System.out.printf("Subtotal       : Rs.%9.2f%n", getSubtotal());
            if (coupon != null)
                System.out.printf("Coupon %-8s: -Rs.%8.2f%n",
                        coupon.getCode(), getDiscount());
            System.out.printf("After discount : Rs.%9.2f%n", getTotal());
        }
    }
