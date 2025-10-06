import java.util.Map;
import java.util.TreeMap;

public class Code15 {
    public static void main(String[] args) {
    
        TreeMap<Integer, String> employees = new TreeMap<>();


        employees.put(105, "Prakash");
        employees.put(102, "Suresh");
        employees.put(108, "Sofia");
        employees.put(101, "Anita");

        System.out.println("TreeMap (sorted by keys):");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
        System.out.println("\nNote: TreeMap automatically sorts the keys in ascending order.");
    }
}
