
import java.util.Scanner;

public class Break {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        for (int i = 0; i <= num; i++) {

            System.out.println(i);

            if (i == 7) {
                break;
            }
        }

        sc.close();
    }
}
