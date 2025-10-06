import java.util.ArrayDeque;
import java.util.Deque;

public class Code20 {
    public static void main(String[] args) {
        
        Deque<String> deque = new ArrayDeque<>();

        
        deque.addFirst("Aakas");
        deque.addLast("Raman");
        deque.addFirst("Surya");
        deque.addLast("Diya");

        System.out.println("Deque after adding elements: " + deque);

        
        String removedFirst = deque.removeFirst();
        String removedLast = deque.removeLast();
        System.out.println("Removed from front: " + removedFirst);
        System.out.println("Removed from rear: " + removedLast);
        System.out.println("Deque after removals: " + deque);

        
        System.out.println("Element at front (peekFirst): " + deque.peekFirst());
        System.out.println("Element at rear (peekLast): " + deque.peekLast());
    }
}
