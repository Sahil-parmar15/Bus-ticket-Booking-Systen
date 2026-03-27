// Payment.java

import java.util.Scanner;

class Payment implements Payable {

    private Scanner sc;  // use SAME scanner

    public Payment(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public boolean makePayment(double amount) {
        System.out.println("\n--- Payment Gateway ---");
        System.out.println("Total Fare: ₹" + amount);
        System.out.println("Select Payment Method:");
        System.out.println("1. UPI\n2. Debit Card\n3. Credit Card\n4. Net Banking\n5. Cash on Delivery");
        System.out.print("Choice: ");

        String ch = sc.nextLine(); // safe

        switch (ch) {
            case "1":
            case "2":
            case "3":
            case "4":
                System.out.println("Processing payment... Payment successful!");
                return true;
            case "5":
                System.out.println("Cash on Delivery selected. Pay at boarding.");
                return true;
            default:
                System.out.println("Invalid option. Payment failed!");
                return false;
        }
    }
}
