import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {
    private String description;
    private LocalDate dueDate;
    private boolean isComplete;

    // Constructor
    public Task(String description, LocalDate dueDate) {
        this.description = description;
        this.dueDate = dueDate;
        this.isComplete = false; // Default state is incomplete
    }

    // --- Getters ---
    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isComplete() {
        return isComplete;
    }

    // --- Setter (for marking complete) ---
    public void markComplete() {
        this.isComplete = true;
    }

    // --- Overriding toString() for display ---
    @Override
    public String toString() {
        String status = isComplete ? "[COMPLETE]" : "[PENDING]";
        String dateString = dueDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy"));

        return String.format("%s %s (Due: %s)", status, description, dateString);
    }
}