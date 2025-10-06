
import java.util.*;

public class Code12 {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(10);
        numbers.add(5);
        numbers.add(20);
        numbers.add(15);
        numbers.add(25);

        System.out.println("TreeSet elements: " + numbers);

        System.out.println("Smallest element: " + numbers.first());
        System.out.println("Largest element: " + numbers.last());

        numbers.remove(15);
        System.out.println("After removing 15: " + numbers);
    }
}
