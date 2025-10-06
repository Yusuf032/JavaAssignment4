
import java.util.*;

public class Code7 {
    
    public static <T> void printCollection(Collection<T> collection) {
        for (T item : collection) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Apple", "Banana", "Cherry");
        Set<Integer> set = new HashSet<>(Arrays.asList(10, 20, 30));
        Queue<Double> queue = new LinkedList<>(Arrays.asList(1.1, 2.2, 3.3));

        System.out.println("List elements:");
        printCollection(list);

        System.out.println("\nSet elements:");
        printCollection(set);

        System.out.println("\nQueue elements:");
        printCollection(queue);
    }
}
