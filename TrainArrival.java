import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter departure hour (0-23):");
        int hour = sc.nextInt();
        System.out.println("Enter departure minute (0-59):");
        int minute = sc.nextInt();
        System.out.println("Enter travel duration in minutes:");
        int duration = sc.nextInt();
        sc.close();

        int total = hour * 60 + minute + duration;

        int days = total / 1440;              
        int arrivalHour = (total % 1440) / 60;
        int arrivalMinute = total % 60;

        System.out.printf("Arrival Time: %02d:%02d", arrivalHour, arrivalMinute);
        if (days > 0) {
            System.out.print(" (+" + days + (days == 1 ? " day)" : " days)"));
        }
    }
}