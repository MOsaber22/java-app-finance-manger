import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FinanceManager {

    private List<Transaction> transactions;

    public FinanceManager() {
        transactions = new ArrayList<>();
    }

    public void addIncome(double amount) {
        transactions.add(new Transaction("Income", amount));
        System.out.println("Income added successfully!");
    }

    public void addExpense(double amount) {
        transactions.add(new Transaction("Expense", amount));
        System.out.println("Expense added successfully!");
    }

    public void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public double getBalance() {
        double balance = 0;

        for (Transaction t : transactions) {
            if (t.getType().equals("Income")) {
                balance += t.getAmount();
            } else {
                balance -= t.getAmount();
            }
        }

        return balance;
    }

    public void saveToFile() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"));

            for (Transaction t : transactions) {
                writer.write(t.getType() + "," + t.getAmount());
                writer.newLine();
            }

            writer.close();
            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("data.txt"));
            String line;

            transactions.clear();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String type = parts[0];
                double amount = Double.parseDouble(parts[1]);

                transactions.add(new Transaction(type, amount));
            }

            reader.close();
            System.out.println("Data loaded successfully!");

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }
}