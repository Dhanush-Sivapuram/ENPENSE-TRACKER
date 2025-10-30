import java.io.*;
import java.util.*;

public class ExpenseTracker {
    private static final String FILE_NAME = "expenses.txt";
    private static final List<Expense> expenses = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadExpenses();
        while (true) {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Summary by Category");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> viewSummary();
                case 4 -> {
                    saveExpenses();
                    System.out.println("💾 Data saved. Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    private static void addExpense() {
        System.out.print("Enter category (Food, Travel, Bills, etc): ");
        String category = sc.nextLine();
        System.out.print("Enter description: ");
        String desc = sc.nextLine();
        System.out.print("Enter amount: ₹");
        double amount = sc.nextDouble();
        sc.nextLine();

        expenses.add(new Expense(category, desc, amount));
        System.out.println("✅ Expense added successfully!");
    }

    private static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("🕳️ No expenses recorded yet!");
            return;
        }
        System.out.println("\n--- ALL EXPENSES ---");
        expenses.forEach(System.out::println);
    }

    private static void viewSummary() {
        if (expenses.isEmpty()) {
            System.out.println("No data to summarize.");
            return;
        }
        Map<String, Double> summary = new HashMap<>();
        for (Expense e : expenses)
            summary.put(e.getCategory(), summary.getOrDefault(e.getCategory(), 0.0) + e.getAmount());

        System.out.println("\n--- SUMMARY BY CATEGORY ---");
        summary.forEach((k, v) -> System.out.printf("%-10s : ₹%.2f%n", k, v));
    }

    private static void saveExpenses() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses)
                writer.println(e.getCategory() + "," + e.getDescription() + "," + e.getAmount());
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(",");
                if (parts.length == 3)
                    expenses.add(new Expense(parts[0], parts[1], Double.parseDouble(parts[2])));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
