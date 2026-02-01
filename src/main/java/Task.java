import java.time.LocalDate;

public class Task {
    private String title;
    private String description;
    private LocalDate dueDate;

    public Task(String title, String description, String dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = LocalDate.parse(dueDate);
    }


}
