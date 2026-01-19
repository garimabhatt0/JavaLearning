package Week3;

import java.util.Scanner;
public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = 5000;   // Initial balance
        int withdrawAmount;

        while (balance > 0) {
            System.out.println("Current balance: $" + balance);
            System.out.print("Enter withdrawal amount: ");
            withdrawAmount = sc.nextInt();

            if (withdrawAmount <= balance) {
                balance = balance - withdrawAmount;
                System.out.println("Withdrawal successful.");
            } else {
                System.out.println("Error: Insufficient balance.");
            }
        }

        System.out.println("Balance is zero. No more withdrawals allowed.");
        sc.close();
    }
}