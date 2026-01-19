package Week3;

import java.util.Scanner;

public class MultiplicationTable {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Take input number
            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            // Generate multiplication table using for loop
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }

            sc.close();
        }
    }
