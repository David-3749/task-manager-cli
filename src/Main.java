public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        manager.addTask("Study Java", "Learn ArrayList");
        manager.addTask("Gym", "Train legs");
        manager.addTask("Read", "Read 20 pages");

        manager.completeTask(1);
        manager.deleteTask(2);
        manager.editTask(3, "Read", "Read 50 pages");

        manager.addTask("Shopping", "Buy groceries");

        manager.listTasks();

        System.out.println(manager.getTaskCount());
        System.out.println(manager.completeTask(99));
    }
}
