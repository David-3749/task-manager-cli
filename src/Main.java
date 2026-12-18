public class Main {
    public static void main(String[] args) {
        Task task = new Task(1, "Study Java", "Learn ArrayList");

        System.out.println(task);

        task.markAsCompleted();

        System.out.println(task);

        task.markAsPending();

        System.out.println(task);
    }
}
