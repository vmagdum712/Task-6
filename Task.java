package TODO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    private String description;
    private LocalDateTime createdAt;

    public Task(String description) {
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public String getFormattedDate() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return createdAt.format(f);
    }

    public String toString() {
        return description + " (Added: " + getFormattedDate() + ")";
    }
}
