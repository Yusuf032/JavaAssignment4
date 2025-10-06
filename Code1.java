
public class Code1 {
    public static void main(String[] args) {
        
        Pair<String, Integer> student = new Pair<>("Alice", 21);

        System.out.println("Name: " + student.getKey());
        System.out.println("Age: " + student.getValue());

        
        student.setKey("Bob");
        student.setValue(22);

        System.out.println("Updated Name: " + student.getKey());
        System.out.println("Updated Age: " + student.getValue());
    }
}


class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }
}
