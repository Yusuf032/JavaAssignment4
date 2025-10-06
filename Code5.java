
import java.util.*;

public class Code5 {
    public static void main(String[] args) {
        
        List<Integer> intList = Arrays.asList(5, 2, 9, 1, 7);
        MinMaxFinder<Integer> intFinder = new MinMaxFinder<>(intList);
        System.out.println("Integer List: " + intList);
        System.out.println("Min: " + intFinder.findMin());
        System.out.println("Max: " + intFinder.findMax());

       
        List<String> strList = Arrays.asList("Apple", "Mango", "Banana", "Peach");
        MinMaxFinder<String> strFinder = new MinMaxFinder<>(strList);
        System.out.println("\nString List: " + strList);
        System.out.println("Min: " + strFinder.findMin());
        System.out.println("Max: " + strFinder.findMax());
    }
}


class MinMaxFinder<T extends Comparable<T>> {
    private List<T> list;

    public MinMaxFinder(List<T> list) {
        this.list = list;
    }

    public T findMin() {
        if (list == null || list.isEmpty()) return null;
        T min = list.get(0);
        for (T item : list) {
            if (item.compareTo(min) < 0) {
                min = item;
            }
        }
        return min;
    }

    public T findMax() {
        if (list == null || list.isEmpty()) return null;
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}

