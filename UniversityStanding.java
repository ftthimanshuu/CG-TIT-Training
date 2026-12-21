import java.util.Scanner;

public class UniversityStanding {

    static String getStanding(int lowest, double score) {
        if (lowest < 40 || score < 4.0) {
            return "Fail";
        } else if (score >= 8.5 && lowest >= 50) {
            return "First Division with Distinction";
        } else if (score >= 6.0) {
            return "First Division";
        }
        return "Pass";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of 3 subjects:");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        int lowest = Math.min(m1, Math.min(m2, m3));

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, getStanding(lowest, score));

        sc.close();
    }
}