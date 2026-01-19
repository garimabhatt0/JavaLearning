package Week3;

public class NumberReverse {
    public static void main(String[] args){
        int number = 12345; // 54321
        int reverse = 0;
        while (number!=0){
            int digit = number % 10;
            reverse = reverse *10 +digit;
            number /= 10;

        }
        System.out.println("reverse="+ reverse);
    }

}
