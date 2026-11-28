package OOP;

import java.util.ArrayList;
import java.util.List;

public class OrderingSystem {
         final List<Customer> customers = new ArrayList<>();
         final List<Restaurant> restaurants = new ArrayList<>();
         final List<Order> orders = new ArrayList<>();
         final List<Payment> payments = new ArrayList<>();
         final List<Coupon> coupons = new ArrayList<>();
         final List<String> deliveryStaff = new ArrayList<>();
         final Admin admin = new Admin("admin", "admin123");
         int nextCustomerID = 1;
         int nextRestaurantID = 1;
         int nextItemID = 1;
         int nextOrderID = 1;
         int nextPaymentID = 1;

         Customer registerCustomer(String name, String phone,
                                          String address, String password) {
            Customer customer = new Customer(nextCustomerID++, name, phone, address, password);
            customers.add(customer);
            return customer;
        }
         Customer loginCustomer(int id, String password) {
            for (Customer customer : customers)
                if (customer.login(id, password)) return customer;
            return null;
        }
         boolean loginAdmin(String username, String password) {
            return admin.login(username, password);
        }
         Restaurant addRestaurant(String name, String address) {
            Restaurant restaurant = new Restaurant(nextRestaurantID++, name, address);
            restaurants.add(restaurant);
            return restaurant;
        }
         MenuItem addFood(Restaurant restaurant, String name, String category,
                                 double price, int stock, boolean vegetarian) {
            MenuItem item = new Food(nextItemID++, name, category, price, stock, vegetarian);
            restaurant.addItem(item);
            return item;
        }
         MenuItem addBeverage(Restaurant restaurant, String name, String category,
                                     double price, int stock, int sizeML) {
            MenuItem item = new Beverage(nextItemID++, name, category, price, stock, sizeML);
            restaurant.addItem(item);
            return item;
        }
         Restaurant findRestaurant(int id) {
            for (Restaurant restaurant : restaurants)
                if (restaurant.getRestaurantID() == id) return restaurant;
            return null;
        }
         boolean removeRestaurant(int id) {
            Restaurant restaurant = findRestaurant(id);
            return restaurant != null && restaurants.remove(restaurant);
        }
         Coupon addCoupon(String code, double percent) {
            Coupon coupon = new Coupon(code, percent);
            coupons.add(coupon);
            return coupon;
        }
         Coupon findCoupon(String code) {
            for (Coupon coupon : coupons)
                if (coupon.getCode().equalsIgnoreCase(code)) return coupon;
            return null;
        }
         Order placeOrder(Cart cart, Restaurant restaurant) {
            if (cart.isEmpty() || restaurant == null) return null;
            for (CartItem item : cart.items) {
                if (restaurant.findItem(item.menuItem.getItemID()) != item.menuItem) {
                    System.out.println("Cart items must belong to the selected restaurant.");
                    return null;
                }
            }
            Order order = new Order(nextOrderID, cart, restaurant);
            if (!order.deductStock()) {
                System.out.println("Not enough stock to place this order.");
                return null;
            }
            nextOrderID++;
            orders.add(order);
            return order;
        }
         boolean payForOrder(Order order, PaymentMethod method) {
            Payment payment = new Payment(nextPaymentID++, order);
            payments.add(payment);
            if (payment.process(method)) return true;
            order.cancel();
            return false;
        }
         Payment findPayment(Order order) {
            for (Payment payment : payments)
                if (payment.getOrder() == order) return payment;
            return null;
        }
         Order findOrder(int id) {
            for (Order order : orders) if (order.getOrderID() == id) return order;
            return null;
        }
         boolean cancelOrder(Order order) {
            if (order == null || !order.cancel()) return false;
            Payment payment = findPayment(order);
            if (payment != null) payment.refund();
            return true;
        }
         List<Order> getOrdersOf(Customer customer) {
            List<Order> result = new ArrayList<>();
            for (Order order : orders)
                if (order.getCustomer() == customer) result.add(order);
            return result;
        }
         void addDeliveryStaff(String name, String phone) {
            deliveryStaff.add(name + " - " + phone);
        }
         void showRestaurants() {
            System.out.println("---- Restaurants ----");
            if (restaurants.isEmpty()) System.out.println("(none)");
            for (Restaurant restaurant : restaurants)
                System.out.println(restaurant.getRestaurantID() + " - "
                        + restaurant.getName() + " (" + restaurant.getAddress() + ")");
        }
         void showAllOrders() {
            System.out.println("---- All Orders ----");
            if (orders.isEmpty()) System.out.println("(no orders yet)");
            for (Order order : orders) order.displaySummary();
        }
         void showCoupons() {
            System.out.println("---- Coupons ----");
            if (coupons.isEmpty()) System.out.println("(none)");
            for (Coupon coupon : coupons) System.out.println(coupon);
        }
         void showDeliveryStaff() {
            System.out.println("---- Delivery Staff ----");
            if (deliveryStaff.isEmpty()) System.out.println("(none)");
            for (String staff : deliveryStaff) System.out.println(staff);
        }
         void salesReport() {
            double revenue = 0;
            int cancelled = 0;
            for (Order order : orders) {
                if (order.getStatus() == OrderStatus.CANCELLED) {
                    cancelled++;
                    continue;
                }
                Payment payment = findPayment(order);
                if (payment != null && "PAID".equals(payment.getStatus()))
                    revenue += order.getTotal();
            }
            System.out.println("======== SALES REPORT ========");
            System.out.println("Total orders     : " + orders.size());
            System.out.println("Active/completed : " + (orders.size() - cancelled));
            System.out.println("Cancelled        : " + cancelled);
            System.out.printf("Revenue (paid)   : Rs.%.2f%n", revenue);
            System.out.println("==============================");
        }
    }
