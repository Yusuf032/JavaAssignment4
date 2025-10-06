import java.util.LinkedHashSet;
import java.util.Iterator;

public class Code13 {
    public static void main(String[] args) {
        LinkedHashSet<String> colors = new LinkedHashSet<>();

        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Yellow");
        colors.add("Green"); // Duplicate element, will not be added

        System.out.println("Iterating using for-each loop:");
        for (String color : colors) {
            System.out.println(color);
        }

        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\nNote: LinkedHashSet preserves the insertion order.");
        System.out.println("The elements appear in the same order they were added.");
    }
}
