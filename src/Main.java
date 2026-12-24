import java.util.Scanner;

public class Main {
    private static final int MIN_TITLE_LENGTH = 3;
    private static final int MAX_TITLE_LENGTH = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int option = 0;
        while (option != 7) {
            showMenu();
            option = readInt(scanner, "Select an option: ");
            switch (option) {
                case 1 -> addTask(scanner, manager);
                case 2 -> manager.listTasks();
                case 3 -> completeTask(scanner, manager);
                case 4 -> reopenTask(scanner, manager);
                case 5 -> editTask(scanner, manager);
                case 6 -> deleteTask(scanner, manager);
                case 7 -> System.out.println("Closing the task manager...");

                default -> System.out.println("Invalid option.");

            }
        }
        scanner.close();


    }

    private static void showMenu() {
        System.out.println("""
                ================================
                          TASK MANAGER
                ================================
                1. Add task
                2. List tasks
                3. Complete task
                4. Reopen task
                5. Edit task
                6. Delete task
                7. Exit
                """);
    }

    private static int readTaskId(Scanner scanner) {
        while (true) {
            int id = readInt(scanner, "\nEnter task ID: ");
            if (id > 0) {
                return id;
            }
            System.out.println("Task ID must be greater than zero.");
        }
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String number = scanner.nextLine().strip();
            try {
                return Integer.parseInt(number);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static String readTitle(Scanner scanner) {
        while (true) {
            System.out.print("\nEnter task title: ");
            String title = scanner.nextLine().strip();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
            } else if (title.length() < MIN_TITLE_LENGTH) {
                System.out.println("Title must contain at least "
                        + MIN_TITLE_LENGTH + " characters.");
            } else if (title.length() > MAX_TITLE_LENGTH) {
                System.out.println("Title must contain at most "
                        + MAX_TITLE_LENGTH + " characters.");
            } else {
                return title;
            }
        }
    }

    private static void addTask(Scanner scanner, TaskManager manager) {
        String title = readTitle(scanner);

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        manager.addTask(title, description);

        System.out.println("Task added successfully.\n");
        manager.listTasks();
    }

    private static void completeTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.completeTask(id)) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Task with ID: " + id + " was marked as completed\n");
        manager.listTasks();
    }

    private static void reopenTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.reopenTask(id)) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Task with ID: " + id + " was reopened\n");
        manager.listTasks();
    }

    private static void editTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (manager.findTaskById(id) == null) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Task found.\n");

        String title = readTitle(scanner);
        System.out.print("Enter new task description: ");
        String description = scanner.nextLine();
        manager.editTask(id, title, description);
        manager.listTasks();
    }

    private static void deleteTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.deleteTask(id)) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Task " + id + " deleted successfully.");
        manager.listTasks();
    }
}
