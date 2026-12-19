public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        manager.listTasks();

        manager.addTask("Study Java", "Learn ArrayList");
        manager.addTask("Go to the gym", "Train legs");
        manager.addTask("Read", "Read 20 pages");

        manager.listTasks();

        System.out.println("Total tasks: " + manager.getTaskCount());

        Task task = manager.findTaskById(2);

        if (task != null) {
            task.markAsCompleted();
        }

        manager.listTasks();
    }
}
