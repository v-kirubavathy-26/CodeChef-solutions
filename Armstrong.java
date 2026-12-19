
import java.util.Scanner;

public class Armstrong {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the digit: ");
        int num = sc.nextInt();

        int t = num;
        int c = 0;
        int t1 = num;

        while (t1 > 0) {
            t1 /= 10;
            c++;
        }

        int rev = 0;

        while (t > 0) {
            int rem = t % 10;
            rev = rev + (int)Math.pow(rem, c);
            t /= 10;
        }

        if (num == rev) {
            System.out.println("It is Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }

        sc.close();
    }
}
