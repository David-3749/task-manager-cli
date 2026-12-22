import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();
        int option = 0;
        while (option != 7) {
            showMenu();
            option = Integer.parseInt(scanner.nextLine());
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

        System.out.print("Select an option: ");
    }

    private static int readTaskId(Scanner scanner) {
        System.out.print("\nEnter task ID: ");
        return Integer.parseInt(scanner.nextLine());
    }

    private static void addTask(Scanner scanner, TaskManager manager) {
        System.out.print("\nEnter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        manager.addTask(title, description);

        System.out.println("Task added successfully.\n");
        manager.listTasks();
    }

    private static void completeTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.completeTask(id)) {
            System.out.println("Task not found");
            return;
        }
        System.out.println("Task with ID: " + id + " was marked as completed\n");
        manager.listTasks();
    }

    private static void reopenTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.reopenTask(id)) {
            System.out.println("Task not found");
            return;
        }
        System.out.println("Task with ID: " + id + " was reopened\n");
        manager.listTasks();
    }

    private static void editTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        Task task = manager.findTaskById(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        if (task.getId() == id) {
            System.out.println("Task found\n");
        } else {
            System.out.println("Task not found");
            return;
        }
        System.out.print("Enter new task title: ");
        String title = scanner.nextLine();
        System.out.print("Enter new task description: ");
        String description = scanner.nextLine();
        manager.editTask(id, title, description);
        manager.listTasks();
    }

    private static void deleteTask(Scanner scanner, TaskManager manager) {
        int id = readTaskId(scanner);
        if (!manager.deleteTask(id)) {
            System.out.println("Task not found");
            return;
        }
        System.out.println("Task " + id + " deleted successfully.");
        manager.listTasks();
    }
}
