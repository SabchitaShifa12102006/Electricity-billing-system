
public class Customer {

    String name;
    String meterNumber;
    String address;

    Customer(String name, String meterNumber, String address) {
        this.name = name;
        this.meterNumber = meterNumber;
        this.address = address;
    }

    void displayCustomer() {
        System.out.println("Customer Name : " + name);
        System.out.println("Meter Number  : " + meterNumber);
        System.out.println("Address       : " + address);
    }
}