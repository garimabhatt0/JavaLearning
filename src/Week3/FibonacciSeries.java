package Week3;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter number of fibonacci series:");
        int number=scanner.nextInt();

        int firstNum = 0;
        int secondNum = 1;

        for (int i = 1; i <=number ; i++) {
            System.out.print(firstNum + " ");
            int nextNum = firstNum + secondNum;
            firstNum = secondNum;
            secondNum = nextNum;

        }


    }
}
