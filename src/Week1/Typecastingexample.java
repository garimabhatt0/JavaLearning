package Week1;

public class Typecastingexample {
    public static void main(String[] args) {
        // type casting
        int number=100;
        double price=100.56;
        price=number; // implicit type casting
        number=(int) price; // explicit type casting
        System.out.println(number);
    }
}
