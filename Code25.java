import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Code25 {
    public static void main(String[] args) {
        
        List<Integer> numbers = new ArrayList<>();
        numbers.add(50);
        numbers.add(20);
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);

        System.out.println("Original list: " + numbers);

        
        Collections.sort(numbers);
        System.out.println("Sorted list: " + numbers);

        
        int key = 40;
        int index = Collections.binarySearch(numbers, key);

        if (index >= 0) {
            System.out.println("Element " + key + " found at index: " + index);
        } else {
            System.out.println("Element " + key + " not found in the list.");
        }
    }
}
