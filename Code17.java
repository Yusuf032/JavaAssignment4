import java.util.LinkedList;
import java.util.Queue;

public class Code17 {
    public static void main(String[] args) {
        Queue<String> ticketQueue = new LinkedList<>();

        ticketQueue.add("Rohan");
        ticketQueue.add("Sneha");
        ticketQueue.add("Karan");
        ticketQueue.add("Meera");

        System.out.println("Ticket booking queue: " + ticketQueue);

        while (!ticketQueue.isEmpty()) {
            String person = ticketQueue.poll();
            System.out.println(person + " has booked the ticket.");
        }
    }
}
