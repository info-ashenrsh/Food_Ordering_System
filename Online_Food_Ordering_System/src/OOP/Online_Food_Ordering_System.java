package OOP;

import java.util.Scanner;
import java.util.List;

public class Online_Food_Ordering_System {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final OrderingSystem SYSTEM = new OrderingSystem();
    private static boolean inputEnded;

    public static void main(String[] args) {
        SYSTEM.addRestaurant("Amba Sewana", "Main Street");
        Restaurant demo1 = SYSTEM.findRestaurant(1);
        SYSTEM.addFood(demo1, "Rice and Curry", "Food", 1000.00, 20, true);
        SYSTEM.addFood(demo1, "Kottu", "Food", 800.00, 20, false);
        SYSTEM.addBeverage(demo1, "Apple Juice", "Drink", 150.00, 20, 300);
        SYSTEM.addBeverage(demo1, "Chocalate Milkshake", "Drink", 200.00, 20, 500);

        SYSTEM.addRestaurant("Flavour House", "High Level Road");
        Restaurant demo2 = SYSTEM.findRestaurant(2);
        SYSTEM.addFood(demo2, "Noodles", "Food", 800.00, 20, true);
        SYSTEM.addFood(demo2, "Rice and Curry ( VEG )", "Food", 800.00, 20, false);
        SYSTEM.addFood(demo2, "Rice and Curry", "Food", 1200.00, 20, true);
        SYSTEM.addFood(demo2, "Kottu", "Food", 1000.00, 20, false);
        SYSTEM.addBeverage(demo2, "Apple Juice", "Drink", 150.00, 20, 300);
        SYSTEM.addBeverage(demo2, "IceCoffee", "Drink", 250.00, 20, 300);

        SYSTEM.addRestaurant("Space Vila", "Galle Road");
        Restaurant demo3 = SYSTEM.findRestaurant(3);
        SYSTEM.addFood(demo3, "Rice and Curry", "Food", 1200.00, 20, false);
        SYSTEM.addFood(demo3, "Rice and Curry ( VEG )", "Food", 800.00, 20, true);
        SYSTEM.addFood(demo3, "Kottu", "Food", 1000.00, 20, false);
        SYSTEM.addFood(demo3, "Kottu ( VEG )", "Food", 800.00, 20, true);
        SYSTEM.addBeverage(demo3, "Watermelon Juice", "Drink", 150.00, 20, 300);
        SYSTEM.addBeverage(demo3, "Mango Juice", "Drink", 150.00, 20, 300);
        SYSTEM.addBeverage(demo3, "Ice Cream", "Drink", 150.00, 10, 1000);


        System.out.println("=====================================");
        System.out.println("   ONLINE FOOD ORDERING SYSTEM");
        System.out.println("Default admin login: admin / admin123");
        System.out.println("=====================================");

        boolean running = true;
        while (running && !inputEnded) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Register as customer");
            System.out.println("2. Customer login");
            System.out.println("3. Admin login");
            System.out.println("0. Exit");
            switch (readInt("Choose: ")) {
                case 1 -> registerCustomer();
                case 2 -> customerLogin();
                case 3 -> adminLogin();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("Thank you. Goodbye!");
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            inputEnded = true;
            return "";
        }
        return SCANNER.nextLine().trim();
    }

    private static String readPhoneNumber(String prompt) {
        while (!inputEnded) {
            String phone = readLine(prompt);
            if (inputEnded) return "";
            if (phone.matches("[0-9]{10}")) return phone;
            System.out.println("Please enter exactly 10 digits.");
        }
        return "";
    }

    private static String readDeliveryAddress(String prompt) {
        while (!inputEnded) {
            String address = readLine(prompt);
            if (inputEnded) return "";
            boolean hasLetter = false;
            for (int i = 0; i < address.length(); i++) {
                if (Character.isLetter(address.charAt(i))) {
                    hasLetter = true;
                    break;
                }
            }
            if (hasLetter) return address;
            System.out.println("Address must contain at least one letter.");
        }
        return "";
    }

    private static int readInt(String prompt) {
        while (!inputEnded) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                if (!inputEnded) System.out.println("Please enter a whole number.");
            }
        }
        return 0;
    }

    private static double readDouble(String prompt) {
        while (!inputEnded) {
            try {
                double value = Double.parseDouble(readLine(prompt));
                if (Double.isFinite(value)) return value;
                System.out.println("Please enter a finite number.");
            } catch (NumberFormatException e) {
                if (!inputEnded) System.out.println("Please enter a valid number.");
            }
        }
        return 0;
    }

    private static void registerCustomer() {
        String name = readLine("Name: ");
        String phone = readPhoneNumber("Phone number: ");
        String address = readDeliveryAddress("Delivery address: ");
        String password = readLine("Password: ");
        if (inputEnded) return;
        if (name.isEmpty() || password.isEmpty()) {
            System.out.println("Name and password cannot be empty.");
            return;
        }
        Customer customer = SYSTEM.registerCustomer(name, phone, address, password);
        System.out.println("Registered successfully! Your customer ID is "
                + customer.getCustomerID());
    }

    private static void customerLogin() {
        int id = readInt("Customer ID: ");
        String password = readLine("Password: ");
        Customer customer = SYSTEM.loginCustomer(id, password);
        if (customer == null) {
            if (!inputEnded) System.out.println("Wrong ID or password.");
            return;
        }
        System.out.println("Welcome, " + customer.getName() + "!");
        customerMenu(customer);
    }

    private static void customerMenu(Customer customer) {
        Cart cart = new Cart(customer);
        Restaurant selectedRestaurant = null;
        boolean loggedIn = true;
        while (loggedIn && !inputEnded) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. Browse restaurants / select one");
            System.out.println("2. Add item to cart");
            System.out.println("3. View cart");
            System.out.println("4. Update / remove cart item");
            System.out.println("5. Apply coupon");
            System.out.println("6. Checkout (place order & pay)");
            System.out.println("7. My orders / order status");
            System.out.println("8. Cancel an order");
            System.out.println("9. My profile");
            System.out.println("0. Logout");
            switch (readInt("Choose: ")) {
                case 1 -> {
                    SYSTEM.showRestaurants();
                    Restaurant restaurant = SYSTEM.findRestaurant(
                            readInt("Enter restaurant ID: "));
                    if (restaurant == null) {
                        System.out.println("Restaurant not found.");
                        break;
                    }
                    if (selectedRestaurant != null && selectedRestaurant != restaurant
                            && !cart.isEmpty()) {
                        cart.clear();
                        System.out.println("Cart cleared (items must be from one restaurant).");
                    }
                    selectedRestaurant = restaurant;
                    selectedRestaurant.displayMenu();
                }
                case 2 -> {
                    if (selectedRestaurant == null) {
                        System.out.println("Select a restaurant first (option 1).");
                        break;
                    }
                    selectedRestaurant.displayMenu();
                    int itemID = readInt("Item ID: ");
                    int quantity = readInt("Quantity: ");
                    cart.addItem(selectedRestaurant.findItem(itemID), quantity);
                }
                case 3 -> cart.displayCart();
                case 4 -> updateCart(cart);
                case 5 -> {
                    String code = readLine("Coupon code: ");
                    if (cart.applyCoupon(SYSTEM.findCoupon(code)))
                        System.out.println("Coupon applied!");
                    else
                        System.out.println("Invalid or inactive coupon.");
                }
                case 6 -> checkout(cart, selectedRestaurant);
                case 7 -> showMyOrders(customer);
                case 8 -> cancelMyOrder(customer);
                case 9 -> showProfile(customer);
                case 0 -> {
                    loggedIn = false;
                    System.out.println("Logged out.");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void showProfile(Customer customer) {
        System.out.println("----- Customer Details -----");
        System.out.println("Customer ID: " + customer.getCustomerID());
        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Phone Number: " + customer.getPhoneNumber());
        System.out.println("Address: " + customer.getAddress());
    }

    private static void updateCart(Cart cart) {
        cart.displayCart();
        if (cart.isEmpty()) return;
        System.out.println("1. Change quantity   2. Remove item");
        int choice = readInt("Choose: ");
        int id = readInt("Item ID: ");
        if (choice == 1) {
            int quantity = readInt("New quantity (0 removes it): ");
            System.out.println(cart.updateItem(id, quantity)
                    ? "Cart updated." : "Could not update.");
        } else if (choice == 2) {
            System.out.println(cart.removeItem(id) ? "Item removed." : "Item not in cart.");
        }
    }

    private static void checkout(Cart cart, Restaurant restaurant) {
        if (cart.isEmpty() || restaurant == null) {
            System.out.println("Your cart is empty.");
            return;
        }
        cart.displayCart();
        if (!readLine("Confirm order? (y/n): ").equalsIgnoreCase("y")) return;
        Order order = SYSTEM.placeOrder(cart, restaurant);
        if (order == null) return;
        order.printBill();
        System.out.println("Payment method: 1. Cash   2. Card");
        int choice = readInt("Choose: ");
        PaymentMethod method = choice == 2
                ? new CardPayment(readLine("Card number (16 digits): "))
                : new CashPayment();
        if (SYSTEM.payForOrder(order, method)) {
            cart.clear();
            System.out.println("Order #" + order.getOrderID() + " placed successfully!");
        } else if (!inputEnded) {
            System.out.println("Payment failed, so the order was cancelled. Your cart is kept.");
        }
    }

    private static void showMyOrders(Customer customer) {
        List<Order> orders = SYSTEM.getOrdersOf(customer);
        if (orders.isEmpty()) {
            System.out.println("You have no orders yet.");
            return;
        }
        System.out.println("---- Your Orders ----");
        for (Order order : orders) {
            order.displaySummary();
            Payment payment = SYSTEM.findPayment(order);
            if (payment != null)
                System.out.println("          Payment: " + payment.getMethod()
                        + " / " + payment.getStatus());
        }
    }

    private static void cancelMyOrder(Customer customer) {
        showMyOrders(customer);
        int id = readInt("Order ID to cancel (0 to go back): ");
        if (id == 0) return;
        Order order = SYSTEM.findOrder(id);
        if (order == null || order.getCustomer() != customer) {
            System.out.println("Order not found.");
        } else if (!SYSTEM.cancelOrder(order)) {
            System.out.println("Too late. Only orders that are still PLACED can be cancelled.");
        }
    }

    private static void adminLogin() {
        String username = readLine("Username: ");
        String password = readLine("Password: ");
        if (!SYSTEM.loginAdmin(username, password)) {
            if (!inputEnded) System.out.println("Wrong admin credentials.");
            return;
        }
        System.out.println("Admin login successful.");
        adminMenu();
    }

    private static void adminMenu() {
        boolean loggedIn = true;
        while (loggedIn && !inputEnded) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add restaurant");
            System.out.println("2. Remove restaurant");
            System.out.println("3. Add menu item");
            System.out.println("4. Update item price");
            System.out.println("5. Update item stock");
            System.out.println("6. Remove menu item");
            System.out.println("7. Create coupon");
            System.out.println("8. Add delivery staff");
            System.out.println("9. View all orders");
            System.out.println("10. Update order status");
            System.out.println("11. Sales report");
            System.out.println("12. View coupons / delivery staff");
            System.out.println("0. Logout");
            switch (readInt("Choose: ")) {
                case 1 -> {
                    SYSTEM.addRestaurant(readLine("Restaurant name: "),
                            readLine("Address: "));
                    System.out.println("Restaurant added.");
                }
                case 2 -> {
                    SYSTEM.showRestaurants();
                    System.out.println(SYSTEM.removeRestaurant(readInt("Restaurant ID: "))
                            ? "Removed." : "Not found.");
                }
                case 3 -> addMenuItem();
                case 4 -> {
                    MenuItem item = pickItem();
                    if (item != null) {
                        item.setPrice(readDouble("New price: Rs."));
                        System.out.println("Price updated.");
                    }
                }
                case 5 -> {
                    MenuItem item = pickItem();
                    if (item != null && item.setStockQuantity(
                            readInt("New stock quantity: "))) {
                        System.out.println("Stock updated. Now "
                                + (item.isAvailable() ? "available." : "sold out."));
                    } else if (item != null) {
                        System.out.println("Stock cannot be negative.");
                    }
                }
                case 6 -> {
                    Restaurant restaurant = pickRestaurant();
                    if (restaurant != null)
                        System.out.println(restaurant.removeItem(readInt("Item ID: "))
                                ? "Removed." : "Not found.");
                }
                case 7 -> {
                    String code = readLine("Coupon code: ");
                    double percent = readDouble("Discount percent: ");
                    if (percent <= 0 || percent > 100) {
                        System.out.println("Percent must be greater than 0 and at most 100.");
                    } else if (SYSTEM.findCoupon(code) != null) {
                        System.out.println("That coupon code already exists.");
                    } else {
                        SYSTEM.addCoupon(code, percent);
                        System.out.println("Coupon created.");
                    }
                }
                case 8 -> {
                    String name = readLine("Name: ");
                    String phone = readPhoneNumber("Phone: ");
                    if (!inputEnded) {
                        SYSTEM.addDeliveryStaff(name, phone);
                        System.out.println("Delivery staff added.");
                    }
                }
                case 9 -> SYSTEM.showAllOrders();
                case 10 -> changeOrderStatus();
                case 11 -> SYSTEM.salesReport();
                case 12 -> {
                    SYSTEM.showCoupons();
                    SYSTEM.showDeliveryStaff();
                }
                case 0 -> {
                    loggedIn = false;
                    System.out.println("Admin logged out.");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMenuItem() {
        Restaurant restaurant = pickRestaurant();
        if (restaurant == null) return;
        String name = readLine("Item name: ");
        String category = readLine("Category: ");
        double price = readDouble("Price: Rs.");
        int stock = readInt("Stock quantity: ");
        if (price < 0 || stock < 0) {
            System.out.println("Price and stock cannot be negative.");
            return;
        }
        System.out.println("1. Food   2. Beverage");
        if (readInt("Item type: ") == 2) {
            int size = readInt("Size in ml: ");
            if (size <= 0) {
                System.out.println("Beverage size must be greater than 0.");
                return;
            }
            SYSTEM.addBeverage(restaurant, name, category, price, stock, size);
        } else {
            boolean vegetarian = readLine("Vegetarian? (y/n): ").equalsIgnoreCase("y");
            SYSTEM.addFood(restaurant, name, category, price, stock, vegetarian);
        }
        System.out.println("Menu item added.");
    }

    private static Restaurant pickRestaurant() {
        SYSTEM.showRestaurants();
        Restaurant restaurant = SYSTEM.findRestaurant(readInt("Restaurant ID: "));
        if (restaurant == null) System.out.println("Restaurant not found.");
        return restaurant;
    }

    private static MenuItem pickItem() {
        Restaurant restaurant = pickRestaurant();
        if (restaurant == null) return null;
        restaurant.displayMenu();
        MenuItem item = restaurant.findItem(readInt("Item ID: "));
        if (item == null) System.out.println("Item not found.");
        return item;
    }

    private static void changeOrderStatus() {
        SYSTEM.showAllOrders();
        Order order = SYSTEM.findOrder(readInt("Order ID: "));
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }
        System.out.println("1. PREPARING   2. OUT_FOR_DELIVERY   3. DELIVERED");
        OrderStatus status = switch (readInt("New status: ")) {
            case 1 -> OrderStatus.PREPARING;
            case 2 -> OrderStatus.OUT_FOR_DELIVERY;
            case 3 -> OrderStatus.DELIVERED;
            default -> null;
        };
        if (status == null) System.out.println("Invalid choice.");
        else order.updateStatus(status);
    }
}
