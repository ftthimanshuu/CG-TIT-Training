import java.util.Scanner;

public class TaxCalaulator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Print Annual income:");
        double income = sc.nextDouble();
        double tax = 0.0;

        if (income <= 300000) {
            tax = 0.0;
        } else if (income <= 700000) {
            tax = (income - 300000) * 0.05;
        } else if (income <= 1200000) {
            tax = (400000 * 0.05) + (income - 700000) *0.10;
        } else {
            tax = (400000 * 0.05) + (500000 * 0.10) + (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax =  tax + cess;
        double takeHome = income - totalTax;

        System.out.println("Base Tax:" + tax);
        System.out.println("Cess (4%):" + cess);
        System.out.println("Total Tax: " + totalTax);
        System.out.println("Net Take Home: " + takeHome);

        sc.close();

    }
}