import java.util.List;
import java.util.ArrayList;

public class TaskManager {
    private final List<Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    public void addTask(String title, String description) {
        Task task = new Task(nextId, title, description);
        tasks.add(task);
        nextId++;
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public Task findTaskById(int id) {
        for (Task task : tasks) {
            if (id == task.getId()) {
                return task;
            }
        }
        return null;
    }

    public boolean completeTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.markAsCompleted();
        return true;
    }

    public boolean reopenTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.markAsPending();
        return true;
    }

    public boolean deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        return tasks.remove(task);
    }

    public boolean editTask(int id, String title, String description) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.setTitle(title);
        task.setDescription(description);
        return true;
    }
}
