package Week3;
import java.util.Scanner;
public class Question {
    static void main(String[] args) {
        String result = "";
        int status = 200;

        switch (status) {
            case 200 -> result = "Ok";
            case 404 -> result = "Not Found";
            case 500 -> result = "Internal Server Error";
            default -> result = "Unknown Status";
        }

        System.out.println(result);
    }
}

