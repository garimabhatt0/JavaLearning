package Week4;

public class VariableScope {
    public static String name;  //staticvariable
    public int age;  //instance variable

    public static void sum(int a, int b){
        int sum = a+b; //local variable

        System.out.println(name);

        if (sum==10){
            int newVal= 0; //local variable

        }
    }
    public static void main(String[] args){
        System.out.println(name);
    }

}
