package Week4;

import java.util.Scanner;

public class ValidateUser {

    public static void validateUser(String username, String password){
        if (username.equals("admin")&& password.equals("admin@123")){
            System.out.println("Login Successful");
        } else {
            System.out.println("Login failed");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter username");
        String username = sc.nextLine();
        System.out.println("Enter a password");
        String password = sc.nextLine();
        validateUser(username,password);

    }


}
