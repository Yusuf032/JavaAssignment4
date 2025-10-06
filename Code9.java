
import java.util.*;

public class Code9 {
    public static void main(String[] args) {
        int n = 10000; 
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

       
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            arrayList.add(0, i);
        }
        long end = System.nanoTime();
        System.out.println("ArrayList - Add at beginning: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            linkedList.add(0, i);
        }
        end = System.nanoTime();
        System.out.println("LinkedList - Add at beginning: " + (end - start) + " ns");

        
        start = System.nanoTime();
        for (int i = 0; i < n / 10; i++) {
            arrayList.remove(arrayList.size() / 2);
        }
        end = System.nanoTime();
        System.out.println("ArrayList - Remove from middle: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < n / 10; i++) {
            linkedList.remove(linkedList.size() / 2);
        }
        end = System.nanoTime();
        System.out.println("LinkedList - Remove from middle: " + (end - start) + " ns");

      
        int sum = 0; 
        start = System.nanoTime();
        for (Integer val : arrayList) {
            sum += val; 
        }
        end = System.nanoTime();
        System.out.println("ArrayList - Iteration: " + (end - start) + " ns");

        start = System.nanoTime();
        for (Integer val : linkedList) {
            sum += val; 
        }
        end = System.nanoTime();
        System.out.println("LinkedList - Iteration: " + (end - start) + " ns");

        System.out.println("Dummy sum: " + sum);
    }
}
