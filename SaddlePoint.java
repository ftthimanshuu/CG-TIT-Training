import java.util.Scanner;

public class SaddlePoint {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matrix = new int[3][3];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            int rowMin = matrix[i][0];
            int minCol = 0;
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] < rowMin) {
                    rowMin = matrix[i][j];
                    minCol = j;
                }
            }

            boolean isColMax = true;
            for (int k = 0; k < rows; i++) {
                if (matrix[k][minCol] > rowMin) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + rowMin + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                sc.close();
                return;
            }
        }
        
        sc.close();
    }
}
