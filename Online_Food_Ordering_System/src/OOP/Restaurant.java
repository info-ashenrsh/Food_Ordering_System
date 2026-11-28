package OOP;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
         final int restaurantID;
         final String name;
         final String address;
         final List<MenuItem> menu = new ArrayList<>();

         Restaurant(int id, String name, String address) {
            this.restaurantID = id;
            this.name = name;
            this.address = address;
        }

         void addItem(MenuItem item) { menu.add(item); }
         boolean removeItem(int id) {
            MenuItem item = findItem(id);
            return item != null && menu.remove(item);
        }
         MenuItem findItem(int id) {
            for (MenuItem item : menu) if (item.getItemID() == id) return item;
            return null;
        }
         void displayMenu() {
            System.out.println("---- Menu of " + name + " ----");
            if (menu.isEmpty()) {
                System.out.println("(no items yet)");
                return;
            }
            for (MenuItem item : menu) item.displayInfo();
        }
         int getRestaurantID() { return restaurantID; }
         String getName() { return name; }
         String getAddress() { return address; }
    }
