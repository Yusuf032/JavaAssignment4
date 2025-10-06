import java.util.*;

class MultiMap<K, V> {
    private Map<K, List<V>> map = new HashMap<>();

    public void put(K key, V value) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }

    public List<V> get(K key) {
        return map.getOrDefault(key, new ArrayList<>());
    }

    public void remove(K key) {
        map.remove(key);
    }

    public void display() {
        for (Map.Entry<K, List<V>> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }
}

public class Code34 {
    public static void main(String[] args) {
        MultiMap<String, String> studentSubjects = new MultiMap<>();

        studentSubjects.put("Arnav", "Math");
        studentSubjects.put("Aarav", "Science");
        studentSubjects.put("Booby", "English");
        studentSubjects.put("Durga", "History");
        studentSubjects.put("Esha", "Math");

        System.out.println("All students with their subjects:");
        studentSubjects.display();

        System.out.println("\nSubjects of Arnav: " + studentSubjects.get("Arnav"));
    }
}

