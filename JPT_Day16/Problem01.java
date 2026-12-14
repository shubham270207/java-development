package JPT_Day16;

import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class Problem01 {

    static Scanner sc = new Scanner(System.in);

    // Method 1: Validate numeric input
    public static double getValidNumber(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();

            try {
                double value = Double.parseDouble(input);

                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Invalid input! Enter a valid number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter numeric input only!");
            }
        }
    }

    // Method 2: Validate payment
    public static void validatePayment(double payment, double balance)
            throws InvalidPaymentException {

        if (payment <= 0) {
            throw new InvalidPaymentException(
                "Payment must be greater than zero!"
            );
        }

        if (payment > balance) {
            throw new InvalidPaymentException(
                "Payment cannot be greater than outstanding fee!"
            );
        }
    }

    // Method 3: Calculate payment
    public static double calculateBalance(double fee, double totalPaid) {
        return fee - totalPaid;
    }

    // Method 4: Display receipt
    public static void displayReceipt(String id, String name,
            double fee, double totalPaid, double balance) {

        System.out.println("\n========== FEE RECEIPT ==========");
        System.out.println("Student ID    : " + id);
        System.out.println("Student Name  : " + name);
        System.out.println("Course Fee    : " + fee);
        System.out.println("Total Paid    : " + totalPaid);
        System.out.println("Remaining Fee : " + balance);

        if (balance == 0) {
            System.out.println("Status        : Paid");
        } else if (totalPaid > 0) {
            System.out.println("Status        : Partially Paid");
        } else {
            System.out.println("Status        : Pending");
        }

        System.out.println("=================================");
    }

    public static void main(String[] args) {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        while (id.trim().isEmpty()) {
            System.out.print("Student ID cannot be empty. Enter again: ");
            id = sc.nextLine();
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        while (name.trim().isEmpty()) {
            System.out.print("Name cannot be empty. Enter again: ");
            name = sc.nextLine();
        }

        double fee;

        // Validate course fee
        while (true) {
            fee = getValidNumber("Enter Course Fee: ");

            if (fee > 0) {
                break;
            }

            System.out.println("Course fee must be greater than zero!");
        }

        double totalPaid = 0;

        // Multiple installments
        while (totalPaid < fee) {

            double balance = calculateBalance(fee, totalPaid);

            System.out.println("\nOutstanding Fee: " + balance);
            System.out.print("Enter installment amount (or DONE to finish): ");

            String input = sc.nextLine();

            if (input.equalsIgnoreCase("DONE")) {
                break;
            }

            double payment;

            try {
                payment = Double.parseDouble(input);

                if (Double.isNaN(payment) || Double.isInfinite(payment)) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
                continue;
            }

            try {
                validatePayment(payment, balance);

                totalPaid += payment;

                System.out.println("Payment successful!");
                System.out.println("Total Paid So Far: " + totalPaid);

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
            }
        }

        double remaining = calculateBalance(fee, totalPaid);

        displayReceipt(id, name, fee, totalPaid, remaining);

        sc.close();
    }
}