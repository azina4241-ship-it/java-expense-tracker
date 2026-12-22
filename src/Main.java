import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Expense> expenses = new ArrayList<>();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- Java Expense Tracker ---");
                System.out.println("1. Add expense\n2. View expenses\n3. Category totals\n4. Save to CSV\n5. Exit");
                System.out.print("Choose an option: ");
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> {
                            System.out.print("Title: ");
                            String title = scanner.nextLine().trim();
                            System.out.print("Category: ");
                            String category = scanner.nextLine().trim();
                            System.out.print("Amount: ");
                            double amount = Double.parseDouble(scanner.nextLine().trim());
                            if (title.isEmpty() || category.isEmpty() || amount <= 0) {
                                System.out.println("Enter a title, category and positive amount.");
                            } else {
                                expenses.add(new Expense(title, category, amount, LocalDate.now()));
                                System.out.println("Expense added.");
                            }
                        }
                        case "2" -> {
                            if (expenses.isEmpty()) System.out.println("No expenses yet.");
                            else expenses.forEach(expense -> System.out.printf(
                                "%s | %s | %.2f | %s%n", expense.date(), expense.title(), expense.amount(), expense.category()));
                        }
                        case "3" -> {
                            Map<String, Double> totals = expenses.stream().collect(Collectors.groupingBy(
                                Expense::category, Collectors.summingDouble(Expense::amount)));
                            if (totals.isEmpty()) System.out.println("No expenses yet.");
                            else totals.forEach((category, total) -> System.out.printf("%s: %.2f%n", category, total));
                        }
                        case "4" -> {
                            List<String> lines = new ArrayList<>();
                            lines.add("title,category,amount,date");
                            expenses.forEach(expense -> lines.add(expense.toCsv()));
                            Files.write(Path.of("expenses.csv"), lines);
                            System.out.println("Saved to expenses.csv");
                        }
                        case "5" -> running = false;
                        default -> System.out.println("Choose a number from 1 to 5.");
                    }
                } catch (NumberFormatException exception) {
                    System.out.println("Please enter a valid amount.");
                } catch (IOException exception) {
                    System.out.println("Could not save file: " + exception.getMessage());
                }
            }
        }
    }
}
