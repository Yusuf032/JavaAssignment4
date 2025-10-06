import java.util.Scanner;
import java.util.TreeMap;
import java.util.Map;

public class Code32 {
    public static void main(String[] args) {
        TreeMap<String, String> studentGrades = new TreeMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Grades Menu ---");
            System.out.println("1. Add Student Grade");
            System.out.println("2. Remove Student");
            System.out.println("3. Query Student Grade");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter grade: ");
                    String grade = scanner.nextLine();
                    studentGrades.put(name, grade);
                    System.out.println("Grade added successfully!");
                    break;

                case 2:
                    System.out.print("Enter student name to remove: ");
                    String removeName = scanner.nextLine();
                    if (studentGrades.remove(removeName) != null) {
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to query: ");
                    String queryName = scanner.nextLine();
                    String result = studentGrades.get(queryName);
                    if (result != null) {
                        System.out.println(queryName + "'s grade: " + result);
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- All Students and Grades ---");
                    if (studentGrades.isEmpty()) {
                        System.out.println("No records found!");
                    } else {
                        for (Map.Entry<String, String> entry : studentGrades.entrySet()) {
                            System.out.println(entry.getKey() + " : " + entry.getValue());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}

