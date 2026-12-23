import java.util.Scanner;

public class BestUnbrokenStreak {
    public static int findBestStreak(int[] profits) {
        if (profits == null || profits.length == 0) {
            return 0;
        }

        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {

            currentStreak = Math.max(profits[i], currentStreak + profits[i]);

            bestStreak = Math.max(bestStreak, currentStreak);
        }

        return bestStreak;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dailyProfitLoss = new int[n];

        for (int i = 0; i < dailyProfitLoss.length; i++) {
            dailyProfitLoss[i] = sc.nextInt();
        }
        
        int result = findBestStreak(dailyProfitLoss);
        
        System.out.println("Best Unbroken Streak Total: " + result);

        sc.close();;
    }
}
