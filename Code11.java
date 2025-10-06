
import java.util.*;

public class Code11 {
    public static void main(String[] args) {
       
        HashSet<String> set = new HashSet<>();

        
        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Apple");  
        set.add("Banana");

       
        System.out.println("HashSet elements: " + set);

        
        System.out.println("Size of HashSet: " + set.size());
    }
}
