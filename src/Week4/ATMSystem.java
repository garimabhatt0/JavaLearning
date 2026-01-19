package Week4;

import java.util.Scanner;

public class ATMSystem {
    static int balance=5000;

    public static void withdrawAmount(int amount){
        if (amount> balance) {
            System.out.println("Insufficient balance");
        } else if (amount<= 0){
            System.out.println("Invalid amount");
        } else {
            int remainingBalance=balance-amount;
            balance=remainingBalance;
            System.out.println("Withdraw amount:"+ amount);
            System.out.println("Remaining balance:" + remainingBalance);
        }

    }
    public static void depositAmount(int amount){
        if (amount <=0){
            System.out.println("Invalid amount");
        }else{
            balance +=amount;
            System.out.println("Deposited amount:"+amount);
        }

    }

    public static void checkBalance(){
        System.out.println("Current balance:"+balance);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isEnd = false;

        while (!isEnd) {
            System.out.println("Choose an option:");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");
            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1:
                    System.out.println("Enter withdraw amount:");
                    int amount = sc.nextInt();
                    withdrawAmount(amount);
                    break;
                case 2:
                    System.out.println("Enter deposit amount:");
                    int depositAmount = sc.nextInt();
                    depositAmount(depositAmount);
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    isEnd=true;
                    break;
                default:
                    System.out.println("Invalid option");
            }


        }

    }
}
