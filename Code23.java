import java.util.ArrayList;
import java.util.Collections;

public class Code23 {
    public static void main(String[] args) {
        
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grapes");

        System.out.println("Original list: " + fruits);

        
        Collections.shuffle(fruits);
        System.out.println("Shuffled list: " + fruits);

        
        Collections.sort(fruits);
        System.out.println("Sorted list: " + fruits);
    }
}
