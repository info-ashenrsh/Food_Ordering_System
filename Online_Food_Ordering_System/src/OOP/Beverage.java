package OOP;

public class Beverage extends MenuItem {
         final int sizeML;
         Beverage(int id, String name, String category, double price,
                         int stock, int sizeML) {
            super(id, name, category, price, stock);
            this.sizeML = sizeML;
        }
        @Override
        protected String extraInfo() { return sizeML + " ml"; }
    }
