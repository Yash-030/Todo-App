
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TodoListApp {

    private List<Task> tasks;
    private Scanner scanner;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public TodoListApp() {
        this.tasks = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        TodoListApp app = new TodoListApp();
        app.run();
    }

    public void run() {
        boolean running = true;
        System.out.println("--- Core Java To-Do List Application ---");

        while (running) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTask();
                    break;
                case "2":
                    viewTasks();
                    break;
                case "3":
                    markTaskComplete();
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting To-Do List. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
            System.out.println(); // Add a blank line for readability
        }
    }

    private void displayMenu() {
        System.out.println("\nSelect an option:");
        System.out.println("1. Add New Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Mark Task as Complete");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private void addTask() {
        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        LocalDate dueDate = null;
        boolean validDate = false;

        // Loop to handle date input validation
        while (!validDate) {
            System.out.print("Enter due date (format YYYY-MM-DD): ");
            String dateStr = scanner.nextLine();
            try {
                dueDate = LocalDate.parse(dateStr, DATE_FORMATTER);
                validDate = true;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }

        Task newTask = new Task(description, dueDate);
        tasks.add(newTask);
        System.out.println("✅ Task added successfully: " + description);
    }

    private void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Your To-Do list is empty! Time to add some tasks.");
            return;
        }

        System.out.println("\n--- Your Tasks ---");
        for (int i = 0; i < tasks.size(); i++) {
            // Display index + 1 for user-friendly numbering
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    private void markTaskComplete() {
        viewTasks();
        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Enter the number of the task to mark as complete: ");

        try {
            // Read user input for the task index
            int taskNumber = Integer.parseInt(scanner.nextLine());

            // Convert user-friendly number (1-based) to list index (0-based)
            int taskIndex = taskNumber - 1;

            if (taskIndex >= 0 && taskIndex < tasks.size()) {
                Task task = tasks.get(taskIndex);
                if (!task.isComplete()) {
                    task.markComplete();
                    System.out.println("🎉 Task marked as complete: " + task.getDescription());
                } else {
                    System.out.println("Task is already complete!");
                }
            } else {
                System.out.println("Invalid task number.");
            }
        } catch (NumberFormatException e) {
            // Core Java Exception Handling for non-integer input
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}
