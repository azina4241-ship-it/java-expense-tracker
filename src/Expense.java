import java.time.LocalDate;

public record Expense(String title, String category, double amount, LocalDate date) {
    public String toCsv() {
        return escape(title) + "," + escape(category) + "," + amount + "," + date;
    }

    private String escape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
