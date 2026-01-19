package Week3;

import java.util.Scanner;

public class CheckPrimeNumber {
    public static void main(String[] args){
                Scanner sc = new Scanner(System.in);

                // Take integer input
                System.out.print("Enter a number: ");
                int num = sc.nextInt();

                boolean isPrime = true;

                // 0 and 1 are not prime numbers
                if (num <= 1) {
                    isPrime = false;
                } else {
                    // Check divisibility using for loop
                    for (int i = 2; i <= num / 2; i++) {
                        if (num % i == 0) {
                            isPrime = false;
                            break;
                        }
                    }
                }

                // Print result
                if (isPrime) {
                    System.out.println("Prime");
                } else {
                    System.out.println("Not Prime");
                }

                sc.close();
            }
        }


