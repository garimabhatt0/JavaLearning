package Week2;

public class JavaString {
    public static void main(String[]args){

        //string
        String name= "john"; // {'j','o','h','n'}
        String name2="john";
        String newVAl= new String("Hello");
        String newVA2= new String("Hello");

        System.out.println(name.length());
        System.out.println(name.charAt(2));
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name + " " + name2);

        // string compare

        System.out.println(name.equals( name2));
        System.out.println(newVAl.equalsIgnoreCase((newVA2)));

        String txt= "This is java";
        System.out.println(txt.substring(5,7));
        System.out.println(txt.substring(5));



    }
}
