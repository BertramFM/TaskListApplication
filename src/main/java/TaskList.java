import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class TaskList<T extends Task> implements Iterable<T> {
// <T extends Task> begrænser til Task og alle klasser der arver fra Task

    private List<T> tasks = new ArrayList<>();

    public void addTask(T task){
        tasks.add(task);
    }

    public List<T> filterByKeyword(String txt){
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(txt.toLowerCase())
                        || t.getDescription().toLowerCase().contains(txt.toLowerCase()))
                .toList();
    }

    public List<T> sortByDueDate(){
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .toList();
    }

    public List<T> getTasksDueToday() {
        return tasks.stream()
                .filter(t -> t.getDueDate().equals(LocalDate.now()))
                .toList();
    }

    public List<T> overdueTasks(){
        return tasks.stream()
                .filter(t -> t.getDueDate().isBefore(LocalDate.now()))
                .toList();
    }

    public void printTasks(List<T> listName){
        listName.forEach(t -> System.out.println(t));
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }
}
