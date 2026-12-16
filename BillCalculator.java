
public class BillCalculator {

    double calculateBill(int units) {

        double amount = 0;

        if (units <= 100) {
            amount = units * 1.50;
        }

        else if (units <= 200) {
            amount = (100 * 1.50)
                   + (units - 100) * 2.50;
        }

        else if (units <= 300) {
            amount = (100 * 1.50)
                   + (100 * 2.50)
                   + (units - 200) * 4.00;
        }

        else {
            amount = (100 * 1.50)
                   + (100 * 2.50)
                   + (100 * 4.00)
                   + (units - 300) * 6.00;
        }

        return amount + 50;
    }
}