import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 0;
        int choice;
        do {
            System.out.println("\n--- Bank Management ---");
            System.out.println("1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Deposit successful.");
                    } else System.out.println("Invalid amount.");
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw <= 0) System.out.println("Invalid amount.");
                    else if (withdraw > balance) System.out.println("Insufficient balance.");
                    else {
                        balance -= withdraw;
                        System.out.println("Withdrawal successful.");
                    }
                    break;
                case 3: System.out.printf("Balance: Rs. %.2f%n", balance); break;
                case 4: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        sc.close();
    }
}
