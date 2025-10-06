
import java.util.Arrays;

public class Code3 {
   
    public static <T> void swapElements(T[] array, int index1, int index2) {
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static void main(String[] args) {
        
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("Before swap (Integer): " + Arrays.toString(intArray));
        swapElements(intArray, 1, 3);
        System.out.println("After swap (Integer): " + Arrays.toString(intArray));

       
        String[] strArray = {"A", "B", "C", "D"};
        System.out.println("\nBefore swap (String): " + Arrays.toString(strArray));
        swapElements(strArray, 0, 2);
        System.out.println("After swap (String): " + Arrays.toString(strArray));
    }
}
