package OOP;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
         final int orderID;
         final Customer customer;
         final Restaurant restaurant;
         final List<OrderItem> items = new ArrayList<>();
         final Coupon coupon;
         final double subtotal;
         final double discount;
         final LocalDateTime orderTime = LocalDateTime.now();
         OrderStatus status = OrderStatus.PLACED;

         Order(int id, Cart cart, Restaurant restaurant) {
            orderID = id;
            customer = cart.customer;
            this.restaurant = restaurant;
            coupon = cart.coupon;
            subtotal = cart.getSubtotal();
            discount = cart.getDiscount();
            for (CartItem cartItem : cart.items)
                items.add(new OrderItem(cartItem.menuItem, cartItem.quantity,
                        cartItem.menuItem.getPrice()));
        }
         boolean deductStock() {
            List<OrderItem> deducted = new ArrayList<>();
            for (OrderItem item : items) {
                if (!item.menuItem.takeStock(item.quantity)) {
                    for (OrderItem previous : deducted)
                        previous.menuItem.restoreStock(previous.quantity);
                    return false;
                }
                deducted.add(item);
            }
            return true;
        }
         boolean cancel() {
            if (status != OrderStatus.PLACED) return false;
            for (OrderItem item : items) item.menuItem.restoreStock(item.quantity);
            status = OrderStatus.CANCELLED;
            return true;
        }
         boolean updateStatus(OrderStatus next) {
            if (status == OrderStatus.CANCELLED || status == OrderStatus.DELIVERED
                    || next == OrderStatus.CANCELLED || next == OrderStatus.PLACED) {
                System.out.println("Invalid status change for order #" + orderID + ".");
                return false;
            }
            status = next;
            return true;
        }
         double getTotal() { return subtotal - discount; }
         int getOrderID() { return orderID; }
         Customer getCustomer() { return customer; }
         OrderStatus getStatus() { return status; }
         void printBill() {
            System.out.println("\n=========== INVOICE ===========");
            System.out.println("Order #" + orderID + "   "
                    + orderTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
            System.out.println("Customer  : " + customer.getName());
            System.out.println("Restaurant: " + restaurant.getName());
            System.out.println("-------------------------------");
            for (OrderItem item : items) {
                System.out.printf("%-20s %2d x %8.2f = %9.2f%n",
                        item.menuItem.getName(), item.quantity, item.unitPrice,
                        item.unitPrice * item.quantity);
            }
            System.out.println("-------------------------------");
            System.out.printf("%-17s: Rs.%9.2f%n", "Subtotal", subtotal);
            if (coupon != null)
                System.out.printf("%-17s: -Rs.%8.2f%n",
                        "Discount (" + coupon.getCode() + ")", discount);
            System.out.printf("%-17s: Rs.%9.2f%n", "TOTAL", getTotal());
            System.out.println("===============================");
        }
         void displaySummary() {
            System.out.printf("Order #%-3d | %-20s | %-16s | Rs.%9.2f%n",
                    orderID, restaurant.getName(), status, getTotal());
        }
    }
