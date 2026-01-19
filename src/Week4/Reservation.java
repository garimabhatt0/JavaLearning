package Week4;

import java.util.Scanner;

public class Reservation {

    public static void checkAvailability(String inputData) {

        String[] reservationArr = {
                "2025-01-21", "2025-01-23", "2025-01-24", "2025-01-29"
        };

        String[] bookedArr = {
                "2025-01-21", "2025-01-23"
        };

        boolean foundInReservation = false;
        boolean isBooked = false;

        for (String date : reservationArr) {
            if (date.equals(inputData)) {
                foundInReservation = true;
                break;
            }
        }

        for (String date : bookedArr) {
            if (date.equals(inputData)) {
                isBooked = true;
                break;
            }
        }

        // Final decision
        if (foundInReservation && !isBooked) {
            System.out.println("Table is available on " + inputData);
        } else if (isBooked) {
            System.out.println("Table is already booked on " + inputData);
        } else {
            System.out.println("No reservation available for " + inputData);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter reservation date: ");
        String inputData = sc.nextLine();
        checkAvailability(inputData);
    }
}