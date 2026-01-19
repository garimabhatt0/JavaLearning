package Week3;

import java.util.Scanner;

public class PasswordAuthentication {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String correctPassword = "garima";
            String enteredPassword;
            int attempts = 0;

            while (attempts < 3) {
                System.out.print("Enter password: ");
                enteredPassword = sc.nextLine();

                if (enteredPassword.equals(correctPassword)) {
                    System.out.println("Access Granted");
                    sc.close();
                    return; // exit the program
                } else {
                    attempts++;
                    System.out.println("Incorrect password");
                }
            }

            System.out.println("Account Locked");
            sc.close();
        }
    }

