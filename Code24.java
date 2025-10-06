import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Code24 {
    public static void main(String[] args) {
        
        List<String> names = new ArrayList<>();
        names.add("Rose");
        names.add("Gagan");
        names.add("Sam");

        System.out.println("Original list: " + names);

        List<String> unmodifiableNames = Collections.unmodifiableList(names);

        System.out.println("Unmodifiable list: " + unmodifiableNames);

        try {
            unmodifiableNames.add("Diana"); 
        } catch (UnsupportedOperationException e) {
            System.out.println("\nException caught: Cannot modify an unmodifiable list!");
        }

        System.out.println("List after attempted modification: " + unmodifiableNames);
    }
}
