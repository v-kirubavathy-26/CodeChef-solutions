
import java.util.Scanner;

public class RightRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rot = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        for (int k = 0; k < rot; k++) {

            int f = a[n - 1];

            for (int i = n - 1; i > 0; i--) {
                a[i] = a[i - 1];
            }

            a[0] = f;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}