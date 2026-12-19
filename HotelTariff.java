import java.util.Scanner;

public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Room (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);
        System.out.print("Nights: ");
        int nights = sc.nextInt();
        System.out.print("Peak Season (Yes/No): ");
        String peak = sc.next();
        System.out.print("Weekend (Yes/No): ");
        String weekend = sc.next();
        System.out.print("Breakfast (Yes/No): ");
        String breakfast = sc.next();

        double rate;
        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        } else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + rate * 0.25;
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}