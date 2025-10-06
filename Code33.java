import java.util.PriorityQueue;

public class Code33 {
    public static void main(String[] args) {
        PriorityQueue<Integer> queue1 = new PriorityQueue<>();
        queue1.add(30);
        queue1.add(10);
        queue1.add(50);

        PriorityQueue<Integer> queue2 = new PriorityQueue<>();
        queue2.add(40);
        queue2.add(20);
        queue2.add(60);

        System.out.println("Queue 1: " + queue1);
        System.out.println("Queue 2: " + queue2);

        // Merge queues
        PriorityQueue<Integer> mergedQueue = new PriorityQueue<>(queue1);
        mergedQueue.addAll(queue2);

        System.out.println("Merged and Sorted Queue: " + mergedQueue);

        System.out.print("Elements in ascending order: ");
        while (!mergedQueue.isEmpty()) {
            System.out.print(mergedQueue.poll() + " ");
        }
    }
}
