import java.util.Scanner;

public class WaterBill {

    static double usageCharge(double usage) {
        if (usage <= 20) {
            return usage * 15;
        } else if (usage <= 50) {
            return 20 * 15 + (usage - 20) * 28;
        }
        return 20 * 15 + 30 * 28 + (usage - 50) * 42;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter water usage in kL:");
        double usage = sc.nextDouble();

        if (usage < 0) {
            System.out.println("Invalid usage");
            sc.close();
            return;
        }

        double charge = usageCharge(usage);
        double total = charge;

        System.out.printf("Usage Charge: Rs " + charge);

        if (usage < 15) {
            total = Math.max(0, charge - 100);
            System.out.print(" | Rebate: Rs 100.00");
        } else if (usage > 60) {
            double levy = charge * 0.12;
            total = charge + levy;
            System.out.printf(" | Levy (12%%): Rs " + levy);
        }

        System.out.printf(" | Total: Rs " + total);

        sc.close();
    }
}