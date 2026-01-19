package Week3;

public class SwitchExample {
    public static void main(String[] args) {
        //switch statement
        String day = "Sunday";

        switch (day) {
            case "Sunday":
                System.out.println("6 am");
                break;
            case "Monday":
                System.out.println("5 am");
                break;
            case "Tuesday":
                System.out.println("7am");
                break;
            default:


        }
        switch (day) {
            case "Sunday" -> System.out.println("6 am");
            case "Monday" -> System.out.println("5 am");
            case "Tuesday" -> System.out.println("7am");
            default -> System.out.println("8 am");
        }
        String result = "";
        switch (day) {
            case "Sunday" -> result = ("6 am");
            case "Monday" -> result = ("5 am");
            case "Tuesday" -> result = ("7am");
            default -> result = ("8 am");
        }
        System.out.println(result);

        //
        String wakeupDay = "Monday";
        String res = switch (wakeupDay) {
            case "Sunday" -> ("6 am");
            case "Monday" -> ("5 am");
            case "Tuesday" -> ("7am");
            default -> ("8 am");
        };
        System.out.println(res);
    }
}
