package OOP;

public class Food extends MenuItem {
         final boolean vegetarian;
         Food(int id, String name, String category, double price,
                     int stock, boolean vegetarian) {
            super(id, name, category, price, stock);
            this.vegetarian = vegetarian;
        }
        @Override
        protected String extraInfo() {
            return vegetarian ? "(Vegetarian)" : "(Non-vegetarian)";
        }
    }
