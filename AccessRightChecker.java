import java.util.Scanner;

public class AccessRightChecker {
    
    static String check (int code, int flag) {
        return (code & flag) != 0 ? "Yes" : "No";
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Permission Code: ");
        int code = sc.nextInt();
        if (code < 0 || code > 7) {
            System.out.println("Invalid Code");
        } else {
            System.out.println("Code " + code + " -> View: " + check(code, 1) + " | Edit: " + check(code, 2) + " | Delete: " + check(code, 4));
        }

        sc.close();
    }
}
