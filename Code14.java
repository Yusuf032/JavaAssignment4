import java.util.HashMap;
import java.util.Map;

public class Code14 {
    public static void main(String[] args) {
        HashMap<Integer, String> employees = new HashMap<>();

      
        employees.put(101, "Alice");
        employees.put(102, "Bob");
        employees.put(103, "Charlie");
        employees.put(104, "Diana");

        System.out.println("Employees HashMap: " + employees);

    
        int keyToCheck = 102;
        if (employees.containsKey(keyToCheck)) {
            System.out.println("Employee with ID " + keyToCheck + " exists: " + employees.get(keyToCheck));
        } else {
            System.out.println("Employee with ID " + keyToCheck + " does not exist.");
        }

    
        System.out.println("\nIterating using KeySet:");
        for (Integer id : employees.keySet()) {
            System.out.println("ID: " + id + ", Name: " + employees.get(id));
        }

        
        System.out.println("\nIterating using EntrySet:");
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
}
