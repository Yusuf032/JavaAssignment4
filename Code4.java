
import java.util.ArrayList;

public class Code4 {
    public static void main(String[] args) {
        
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println("Top of Integer stack: " + intStack.peek());
        System.out.println("Popped: " + intStack.pop());
        System.out.println("Top after pop: " + intStack.peek());

        
        Stack<String> strStack = new Stack<>();
        strStack.push("Java");
        strStack.push("Generics");
        System.out.println("\nTop of String stack: " + strStack.peek());
        System.out.println("Popped: " + strStack.pop());
        System.out.println("Top after pop: " + strStack.peek());
    }
}


class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (items.isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (items.isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        return items.get(items.size() - 1);
    }
}
