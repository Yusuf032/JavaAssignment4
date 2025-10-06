
import java.util.*;

public class Code10 {
    public static void main(String[] args) {
      
        ArrayList<String> list = new ArrayList<>();

        
        list.add("Banana");
        list.add("Apple");
        list.add("Mango");
        list.add("Cherry");
        list.add("Orange");

        System.out.println("Original List: " + list);

       
        Collections.sort(list);
        System.out.println("Sorted Alphabetically: " + list);

       
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Sorted Reverse Alphabetically: " + list);
    }
}
