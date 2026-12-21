import java.util.Scanner;

public class AirConditioner {

    static String adjustModeSummer (int roomTemp) {
        if (roomTemp > 28) {
            return "High Cool";
        } else if (roomTemp >= 23 && roomTemp <= 28) {
            return "Eco Cool";
        } else {
            return "Fan Only";
        }

    }

    static String adjustModeWinter (int roomTemp) {
        if (roomTemp < 16) {
            return "High Heat";
        } else if (roomTemp >= 16 && roomTemp <= 22) {
            return "Eco Heat";
        } else {
            return "Fan Only";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Season:");
        char season = Character.toUpperCase(sc.next().charAt(0));
        String s;

        System.out.println("Enter the room temperature:");
        int roomTemp = sc.nextInt();

        String mode;

        if (season == 'S') {
            s = "Summer";
            mode = adjustModeSummer(roomTemp);
        } else {
            s = "Winter";
            mode = adjustModeWinter(roomTemp);
        }

        System.out.println("Season: " + s + " | Temp: " + roomTemp + " c -> Mode: " + mode);

        sc.close();

    }
}
