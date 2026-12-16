
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ELECTRICITY BILLING SYSTEM =====");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Meter Number: ");
        String meter = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units!");
            sc.close();
            return;
        }

        Customer customer =
            new Customer(name, meter, address);

        BillCalculator calculator =
            new BillCalculator();

        double total = calculator.calculateBill(units);

        System.out.println("\n========== ELECTRICITY BILL ==========");

        customer.displayCustomer();

        System.out.println("Units Consumed : " + units);
        System.out.println("Fixed Charge   : Rs. 50");
        System.out.println("--------------------------------------");

        System.out.printf("Total Bill     : Rs. %.2f%n", total);

        System.out.println("======================================");
        System.out.println("Thank you for using our service!");

        sc.close();
    }
}