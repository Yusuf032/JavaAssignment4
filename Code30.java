import java.util.ArrayList;
import java.util.Scanner;

public class Code30 {
    public static void main(String[] args) {
        ArrayList<String> todoList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- To-Do List Menu ---");
            System.out.println("1. Add Task");
            System.out.println("2. Remove Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter task to add: ");
                    String task = scanner.nextLine();
                    todoList.add(task);
                    System.out.println("Task added!");
                    break;

                case 2:
                    System.out.print("Enter task number to remove: ");
                    int index = scanner.nextInt();
                    if (index > 0 && index <= todoList.size()) {
                        todoList.remove(index - 1);
                        System.out.println("Task removed!");
                    } else {
                        System.out.println("Invalid task number!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Your To-Do List ---");
                    if (todoList.isEmpty()) {
                        System.out.println("No tasks added yet!");
                    } else {
                        for (int i = 0; i < todoList.size(); i++) {
                            System.out.println((i + 1) + ". " + todoList.get(i));
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting To-Do List. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 4);

        scanner.close();
    }
}
