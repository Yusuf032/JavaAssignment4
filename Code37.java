import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Code37 {
    public static void main(String[] args) {
        Map<String, String> bookCatalog = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Book Catalog System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Search Book by Title");
            System.out.println("3. Display All Books");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    bookCatalog.put(title, author);
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = scanner.nextLine();
                    if (bookCatalog.containsKey(searchTitle)) {
                        System.out.println("Author: " + bookCatalog.get(searchTitle));
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- All Books ---");
                    if (bookCatalog.isEmpty()) {
                        System.out.println("No books in catalog!");
                    } else {
                        for (Map.Entry<String, String> entry : bookCatalog.entrySet()) {
                            System.out.println("Title: " + entry.getKey() + " | Author: " + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Book Title to Remove: ");
                    String removeTitle = scanner.nextLine();
                    if (bookCatalog.remove(removeTitle) != null) {
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Book Catalog...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
