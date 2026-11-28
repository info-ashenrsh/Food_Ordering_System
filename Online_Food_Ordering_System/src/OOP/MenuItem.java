package OOP;

public abstract class MenuItem {
         final int itemID;
         final String name;
         final String category;
         double price;
         int stockQuantity;

         MenuItem(int itemID, String name, String category,
                         double price, int stockQuantity) {
            this.itemID = itemID;
            this.name = name;
            this.category = category;
            this.price = price;
            this.stockQuantity = stockQuantity;
        }

         void displayInfo() {
            System.out.printf("%-4d %-22s %-10s Rs.%-8.2f Stock: %-4d %s %s%n",
                    itemID, name, category, price, stockQuantity,
                    isAvailable() ? "Available" : "Sold out", extraInfo());
        }

        protected String extraInfo() { return ""; }
         int getItemID() { return itemID; }
         String getName() { return name; }
         double getPrice() { return price; }
         int getStockQuantity() { return stockQuantity; }
         boolean isAvailable() { return stockQuantity > 0; }
         void setPrice(double price) {
            if (Double.isFinite(price) && price >= 0) this.price = price;
        }
         boolean setStockQuantity(int quantity) {
            if (quantity < 0) return false;
            stockQuantity = quantity;
            return true;
        }
         boolean takeStock(int quantity) {
            if (quantity <= 0 || quantity > stockQuantity) return false;
            stockQuantity -= quantity;
            return true;
        }
         void restoreStock(int quantity) { stockQuantity += quantity; }
    }
