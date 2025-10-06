import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Code35 {
    public static void main(String[] args) {
        Map<Integer, Double> bankAccounts = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Simple Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = scanner.nextInt();
                    if (bankAccounts.containsKey(id)) {
                        System.out.println("Account already exists!");
                    } else {
                        bankAccounts.put(id, 0.0);
                        System.out.println("Account created successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    id = scanner.nextInt();
                    if (bankAccounts.containsKey(id)) {
                        System.out.print("Enter deposit amount: ");
                        double deposit = scanner.nextDouble();
                        bankAccounts.put(id, bankAccounts.get(id) + deposit);
                        System.out.println("Deposit successful!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    id = scanner.nextInt();
                    if (bankAccounts.containsKey(id)) {
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = scanner.nextDouble();
                        double balance = bankAccounts.get(id);
                        if (withdraw <= balance) {
                            bankAccounts.put(id, balance - withdraw);
                            System.out.println("Withdrawal successful!");
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Customer ID: ");
                    id = scanner.nextInt();
                    if (bankAccounts.containsKey(id)) {
                        System.out.println("Balance: ₹" + bankAccounts.get(id));
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.println("\n--- All Accounts ---");
                    if (bankAccounts.isEmpty()) {
                        System.out.println("No accounts found!");
                    } else {
                        for (Map.Entry<Integer, Double> entry : bankAccounts.entrySet()) {
                            System.out.println("Customer ID: " + entry.getKey() + ", Balance: ₹" + entry.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        scanner.close();
    }
}
