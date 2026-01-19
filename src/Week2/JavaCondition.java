package Week2;


import java.util.Scanner;

public class JavaCondition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        int day = 1;
        if (day == 1) {
            System.out.println("Sun");
        } else if (day ==2){
            System.out.println("Mon");
        } else if (day == 3){
            System.out.println("True");
        } else {
            System.out.println("Some other day");
        }

    }
}


