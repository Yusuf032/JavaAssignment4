import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Code31 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        HashMap<Character, Integer> charCount = new HashMap<>();
        input = input.replaceAll("\\s+", "").toLowerCase();

        for (char c : input.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        System.out.println("\nCharacter Frequencies:");
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        scanner.close();
    }
}
