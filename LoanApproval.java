import java.util.Scanner;

public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Credit Score");
        int creditScore = sc.nextInt();
        if (creditScore < 0 || creditScore > 900) {
            System.out.println("Invalid Credit Score");
            sc.close();
            return ;
        }

        System.out.println("Enter Annual income");
        int annualIncome = sc.nextInt();

        System.out.println("Enter Debt Ratio");
        double debtRatio = sc.nextDouble();

        if (creditScore < 600) {
            System.out.println("Rejected");
        } else if ((creditScore >= 600 && creditScore <= 749) && debtRatio <= 35 && annualIncome >= 400000) {
            System.out.println("Approved (Standard 11.5%");
        } else if (creditScore >= 750 && debtRatio <= 40) {
            System.out.println("Approved (Prime 9.0%)");
        } else {
            System.out.println("Submitted for Manual Review");
        }

        sc.close();

    }
}
