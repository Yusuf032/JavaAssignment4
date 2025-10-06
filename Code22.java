import java.util.concurrent.CopyOnWriteArrayList;

public class Code22 {
    public static void main(String[] args) {
      
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("Ravi");
        list.add("Bharat");
        list.add("Chitra");
        list.add("Sheela");

        System.out.println("Original list: " + list);

        
        Thread t1 = new Thread(() -> {
            System.out.println("\nThread 1 is iterating:");
            for (String name : list) {
                System.out.println(name);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        });

        
        Thread t2 = new Thread(() -> {
            System.out.println("\nThread 2 is modifying the list:");
            list.add("Eve");
            list.remove("Bob");
            System.out.println("List after modifications: " + list);
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nFinal list: " + list);
    }
}
