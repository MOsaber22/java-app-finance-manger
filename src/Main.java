import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FinanceManager manager = new FinanceManager();
        int choice;

        do {
            System.out.println("\n=== Personal Finance Manager ===");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View All Transactions");
            System.out.println("4. View Balance");
            System.out.println("5. Save to File");
            System.out.println("6. Load from File");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter income amount: ");
                    double income = scanner.nextDouble();
                    scanner.nextLine();
                    manager.addIncome(income);
                    break;

                case 2:
                    System.out.print("Enter expense amount: ");
                    double expense = scanner.nextDouble();
                    scanner.nextLine();
                    manager.addExpense(expense);
                    break;

                case 3:
                    manager.viewTransactions();
                    break;

                case 4:
                    System.out.println("Current Balance: " + manager.getBalance());
                    break;

                case 5:
                    manager.saveToFile();
                    break;

                case 6:
                    manager.loadFromFile();
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }
}