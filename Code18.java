import java.util.PriorityQueue;

public class Code18 {
    public static void main(String[] args) {
        PriorityQueue<Task> taskQueue = new PriorityQueue<>();

       
        taskQueue.add(new Task("Complete Assignment", 2));
        taskQueue.add(new Task("Attend Lecture", 1));
        taskQueue.add(new Task("Buy Groceries", 4));
        taskQueue.add(new Task("Workout", 3));

       
        System.out.println("Tasks in PriorityQueue:");
        for (Task t : taskQueue) {
            System.out.println(t);
        }

       
        Task removedTask = taskQueue.poll();
        System.out.println("\nRemoved highest-priority task: " + removedTask);

       
        System.out.println("\nRemaining tasks:");
        for (Task t : taskQueue) {
            System.out.println(t);
        }
    }
}


class Task implements Comparable<Task> {
    String name;
    int priority; 

    Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(Task t) {
        return this.priority - t.priority; 
    }

    @Override
    public String toString() {
        return "Task: " + name + ", Priority: " + priority;
    }
}
