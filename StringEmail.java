import java.util.Scanner;
public class StringEmail {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String s =sc. nextLine();
		int a = s.indexOf('@');
        int d = s.lastIndexOf('.');

        if(a > 0 && d > a + 1 && d < s.length() - 1
                && s.indexOf('@') == s.lastIndexOf('@')) {

            System.out.println("Valid Email");
        }
        else {
            System.out.println("Invalid Email");
        }

        sc.close();
    }

}


