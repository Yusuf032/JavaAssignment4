
public class Code2 {
    public static void main(String[] args) {
       
        Box<String> stringBox = new Box<>();
        stringBox.addItem("Hello Generics");
        System.out.println("String item: " + stringBox.getItem());

        
        Box<Integer> intBox = new Box<>();
        intBox.addItem(123);
        System.out.println("Integer item: " + intBox.getItem());
    }
}


class Box<T> {
    private T item;

    public void addItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}
