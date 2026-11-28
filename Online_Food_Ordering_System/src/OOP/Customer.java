package OOP;

public class Customer {
         final int customerID;
         final String name;
         final String phoneNumber;
         final String address;
         final String password;

         Customer(int customerID, String name, String phoneNumber,
                         String address, String password) {
            this.customerID = customerID;
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.address = address;
            this.password = password;
        }

         int getCustomerID() { return customerID; }
         String getName() { return name; }
         String getPhoneNumber() { return phoneNumber; }
         String getAddress() { return address; }
         boolean login(int id, String enteredPassword) {
            return customerID == id && password.equals(enteredPassword);
        }
    }
