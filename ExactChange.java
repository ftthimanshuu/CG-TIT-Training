import java.util.Scanner;

public class ExactChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the amount paid:");
        int paid = sc.nextInt();
        System.out.println("Enter the ticket fare:");
        int fare = sc.nextInt();
        sc.close();

        if (paid < fare) {
            System.out.println("Insufficient amount");
            return;
        }

        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        String result = "";

        for (int note : notes) {
            int count = change / note;
            change %= note;
            if (count > 0) {
                if (!result.isEmpty()) result += " | ";
                result += note + "x" + count;
            }
        }
        System.out.println(result);
    }
}