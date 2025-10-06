import java.util.Stack;

public class Code19 {
    public static void main(String[] args) {
        
        Stack<String> stack = new Stack<>();

       
        stack.push("Math Assignment");
        stack.push("English Essay");
        stack.push("Physics Lab Report");
        stack.push("Chemistry Notes");

        System.out.println("Stack after pushing elements: " + stack);

        
        System.out.println("Top element (peek): " + stack.peek());

        
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        
        System.out.println("Is the stack empty? " + stack.isEmpty());
    }
}
