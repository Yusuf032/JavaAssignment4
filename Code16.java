import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Code16 {
    public static void main(String[] args) {

        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(103, "Krishna");
        hashMap.put(101, "Ravi");
        hashMap.put(104, "Mohan");
        hashMap.put(102, "Chitra");


        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(103, "Krishna");
        linkedHashMap.put(101, "Ravi");
        linkedHashMap.put(104, "Mohan");
        linkedHashMap.put(102, "Chitra");


        System.out.println("HashMap iteration order:");
        for (Map.Entry<Integer, String> entry : hashMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }


        System.out.println("\nLinkedHashMap iteration order:");
        for (Map.Entry<Integer, String> entry : linkedHashMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
        System.out.println("\nNote:");
        System.out.println("- HashMap does NOT preserve insertion order.");
        System.out.println("- LinkedHashMap preserves insertion order.");
    }
}
