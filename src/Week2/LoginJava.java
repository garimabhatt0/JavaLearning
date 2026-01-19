package Week2;

import java.util.Scanner;

public class LoginJava {
    public static void main(String[] args){
        String validUsername="admin";
        String validPwd="admin@123";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter username");
        String username=sc.nextLine();
        String password=sc.nextLine();
        if (username.equals(validUsername) && password.equals(validPwd)){
            System.out.println("Login Successful");
        } else if (!username.equals(validUsername) && !password.equals(validPwd)){
            System.out.println("Both username and password are invalid");
        } else if (!username.equals(validUsername) && password.equals(validPwd)) {
            System.out.println("Invalid Username");
        } else {
            System.out.println("Invalid Password");
        }




    }
}
