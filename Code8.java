
import java.util.*;

public class Code8 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");

        System.out.println("After adding elements: " + list);

        list.remove("Banana");
        System.out.println("After removing 'Banana': " + list);

        list.remove(1); // removes element at index 1
        System.out.println("After removing element at index 1: " + list);

        list.set(0, "Orange");
        System.out.println("After replacing element at index 0 with 'Orange': " + list);

        System.out.println("Final List: " + list);
    }
}
