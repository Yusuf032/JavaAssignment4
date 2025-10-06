import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Code26 {
    public static void main(String[] args) {
        List<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Red");

        System.out.println("List of colors: " + colors);

        String element1 = "Red";
        String element2 = "Blue";
        String element3 = "Yellow";

        System.out.println("Frequency of " + element1 + ": " + Collections.frequency(colors, element1));
        System.out.println("Frequency of " + element2 + ": " + Collections.frequency(colors, element2));
        System.out.println("Frequency of " + element3 + ": " + Collections.frequency(colors, element3));
    }
}
