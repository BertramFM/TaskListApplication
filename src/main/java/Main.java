public class Main {
    public static void main(String[] args){

        TaskList<Task> tl = new TaskList<>();


        tl.addTask(new Task(
                "Make friday Exercise",
                "Tasks list",
                "2026-02-03"
        ));

        tl.addTask(new Task(
                "Study Lambda",
                "try method reference",
                "2026-01-30"
        ));

        tl.addTask(new GardenTask(
                "Sweep leaves",
                "Use the rake in the shed",
                "2026-02-02",
                "Front yard"
        ));

        tl.addTask(new GardenTask(
                "Cut branches",
                "cut 10 branches",
                "2026-02-04",
                "Backyard"
        ));

        System.out.println("===== Filter by keyword 'branches' =====");
        tl.printTasks(tl.filterByKeyword("branches"));
        System.out.println("\n===== Filter by keyword 'lambda' =====");
        tl.printTasks(tl.filterByKeyword("lambda"));

        System.out.println("\n===== Tasks sorted by due date =====");
        tl.printTasks(tl.sortByDueDate());

        System.out.println("\n===== Tasks due today =====");
        tl.printTasks(tl.getTasksDueToday());

        System.out.println("\n===== Overdue tasks =====");
        tl.printTasks(tl.overdueTasks());

    }
}
