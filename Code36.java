import java.util.Map;
import java.util.WeakHashMap;

public class Code36 {
    public static void main(String[] args) throws InterruptedException {
        Map<Object, String> weakMap = new WeakHashMap<>();

        Object key1 = new Object();
        Object key2 = new Object();

        weakMap.put(key1, "Value 1");
        weakMap.put(key2, "Value 2");

        System.out.println("Before GC: " + weakMap);

        key1 = null; 
        System.gc(); 

        Thread.sleep(1000); 

        System.out.println("After GC: " + weakMap);
    }
}

