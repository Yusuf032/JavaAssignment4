import java.util.*;

public class Code28 {
    public static void main(String[] args) {
       
        Map<String, Integer> studentMarks = new HashMap<>();
        studentMarks.put("Alane", 85);
        studentMarks.put("Brad", 92);
        studentMarks.put("Chandani", 78);
        studentMarks.put("David", 92);
        studentMarks.put("Drake", 88);

        System.out.println("Original Map: " + studentMarks);

        
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(studentMarks.entrySet());

        
        Collections.sort(entryList, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return e1.getValue() - e2.getValue(); 
            }
        });

        
        Map<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : entryList) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        System.out.println("\nMap sorted by values (ascending): " + sortedMap);
    }
}
