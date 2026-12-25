public class Task {
    private static final int MIN_TITLE_LENGTH = 3;
    private static final int MAX_TITLE_LENGTH = 100;

    private final int id;
    private String title;
    private String description;
    private boolean completed;

    public Task(int id, String title, String description) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Task ID must be greater than zero.");
        }
        this.id = id;
        this.title = validateTitle(title);
        this.description = validateDescription(description);
        this.completed = false;
    }

    public static String validateTitle(String title) {
        if (title == null) {
            throw new IllegalArgumentException(
                    "Title cannot be null."
            );
        }
        title = title.strip();
        if (title.isEmpty()) {
            throw new IllegalArgumentException(
                    "Title cannot be empty."
            );
        }
        if (title.length() < MIN_TITLE_LENGTH) {
            throw new IllegalArgumentException(
                    "Title must contain at least "
                            + MIN_TITLE_LENGTH + " characters."
            );
        }
        if (title.length() > MAX_TITLE_LENGTH) {
            throw new IllegalArgumentException(
                    "Title must contain at most "
                            + MAX_TITLE_LENGTH + " characters."
            );
        }
        return title;
    }

    private static String validateDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException(
                    "Description cannot be null."
            );
        }
        return description.strip();
    }


    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = validateTitle(title);
    }

    public void setDescription(String description) {
        this.description = validateDescription(description);
    }

    public void markAsCompleted() {
        this.completed = true;
    }

    public void markAsPending() {
        this.completed = false;
    }

    @Override
    public String toString() {
        String status = completed ? "[X] " : "[ ] ";
        return status + id + " - " + title + ": " + description;
    }
}
