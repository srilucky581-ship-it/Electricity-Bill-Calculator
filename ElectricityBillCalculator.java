
import java.util.Scanner;

public class ElectricityBillCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Electricity Bill Calculator ===");

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid Units!");
        } else {

            double bill = calculateBill(units);

            System.out.println("\n--- Electricity Bill ---");
            System.out.println("Customer ID: " + id);
            System.out.println("Customer Name: " + name);
            System.out.println("Units Consumed: " + units);
            System.out.println("Total Bill: Rs. " + bill);
        }

        sc.close();
    }

    static double calculateBill(int units) {

        double bill = 0;

        if (units <= 100) {
            bill = units * 2;
        } 
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } 
        else if (units <= 300) {
            bill = (100 * 2) + (100 * 3)
                    + (units - 200) * 5;
        } 
        else {
            bill = (100 * 2) + (100 * 3)
                    + (100 * 5) + (units - 300) * 7;
        }

        return bill;
    }
}
