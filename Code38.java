import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Code38 {
    public static void main(String[] args) {
        TreeMap<String, Double> products = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Product Catalog ---");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Display All Products (Sorted by Name)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Product Price: ");
                    double price = scanner.nextDouble();
                    products.put(name, price);
                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Product Name to Remove: ");
                    String removeName = scanner.nextLine();
                    if (products.remove(removeName) != null) {
                        System.out.println("Product removed successfully!");
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Product List (Sorted by Name) ---");
                    if (products.isEmpty()) {
                        System.out.println("No products available!");
                    } else {
                        for (Map.Entry<String, Double> entry : products.entrySet()) {
                            System.out.println("Product: " + entry.getKey() + " | Price: ₹" + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting Product Catalog...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}
