import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("General form of quadratic equation: ax^2 + bx + c = 0");

        System.out.println("Enter cofficient a");
        int a = sc.nextInt();

        if (a == 0) {
            System.out.println("Coefficient 'a' cannot be 0 for a quadratic equation.");
            sc.close();
            return;
        }

        System.out.println("Enter cofficient b");
        int b = sc.nextInt();

        System.out.println("Enter cofficient c");
        int c = sc.nextInt();

        double discriminant = (b * b) - (4 * a * c);

        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", discriminant);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", discriminant);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", discriminant);
        }

        sc.close();
    }
}
