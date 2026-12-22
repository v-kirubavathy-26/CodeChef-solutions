import java.util.Scanner;

public class SumProduct {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int row = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int col = sc.nextInt();

        int[][] arr = new int[row][col];

        int sum = 0;
        int product = 1;

        System.out.println("Enter array elements:");

       
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

       
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                sum = sum + arr[i][j];
                product = product * arr[i][j];
            }
        }

        System.out.println("Sum = " + sum);
        System.out.println("Product = " + product);

        sc.close();
    }
}