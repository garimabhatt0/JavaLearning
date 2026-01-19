package Week3;

public class ArrayExample {
    public static void main(String[] args){
        // 1 2 3 4 5
        int[] n1={1,2,3,4,5};
        System.out.println(n1[3]);
        n1[2] = 100;


        for(int i = 0; i<n1.length; i++) {
            System.out.println(n1[1]);
        }

        // for each loop
        for (int value : n1) {
            System.out.println(value);
        }

    }
}

