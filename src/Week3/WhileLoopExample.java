package Week3;

public class WhileLoopExample {
    public static void main(String[] args){
        //1 to 100
        int i=1;

        while(i <= 100){
            System.out.println(i);
            i++;

        }
        //sum of digit
        int number=12345;  //15
        int sum=0;
        while(number !=0){
            int digit = number%10;
            sum+= digit;
            number /= 10;



        }
        System.out.println("sum=" +sum);
    }

}
