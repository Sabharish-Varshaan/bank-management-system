import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("=========================================");
        System.out.println("   Welcome to the Bank Management System ");
        System.out.println("=========================================");

        while (isRunning) {
            printMenu();
            System.out.print("Enter your choice: ");

            // Validate that the input is an integer
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.\n");
                scanner.next(); // Clear the invalid input
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline left-over

            switch (choice) {
                case 1:
                    System.out.println("[Placeholder] Creating a new account...\n");
                    break;
                case 2:
                    System.out.println("[Placeholder] Depositing money...\n");
                    break;
                case 3:
                    System.out.println("[Placeholder] Withdrawing money...\n");
                    break;
                case 4:
                    System.out.println("[Placeholder] Checking account balance...\n");
                    break;
                case 5:
                    System.out.println("Exiting the system. Thank you for banking with us!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. Exit");
    }
}
