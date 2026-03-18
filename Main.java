import java.util.*;

class Task {
    String id;
    int deadline;
    int profit;

    Task(String id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class Main {

    public static void scheduleTasks(List<Task> tasks) {

        // Sort by profit descending
        tasks.sort((a, b) -> b.profit - a.profit);

        int maxDeadline = 0;
        for (Task t : tasks) {
            maxDeadline = Math.max(maxDeadline, t.deadline);
        }

        Task[] schedule = new Task[maxDeadline + 1];

        for (Task task : tasks) {
            for (int slot = task.deadline; slot > 0; slot--) {
                if (schedule[slot] == null) {
                    schedule[slot] = task;
                    break;
                }
            }
        }

        int totalProfit = 0;

        System.out.println("\nScheduled Tasks:");
        for (int i = 1; i <= maxDeadline; i++) {
            if (schedule[i] != null) {
                System.out.println("Slot " + i + " -> " + schedule[i].id);
                totalProfit += schedule[i].profit;
            }
        }

        System.out.println("Total Profit: " + totalProfit);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Task> tasks = new ArrayList<>();

        System.out.print("Enter number of tasks: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Task ID: ");
            String id = sc.next();

            System.out.print("Deadline: ");
            int d = sc.nextInt();

            System.out.print("Profit: ");
            int p = sc.nextInt();

            tasks.add(new Task(id, d, p));
        }

        scheduleTasks(tasks);
    }
}