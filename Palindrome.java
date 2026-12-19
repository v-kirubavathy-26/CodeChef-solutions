import java.util.Scanner;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the palindrom");
		int num = sc.nextInt();
		int t=num;
		
		int rev=0;
		
		while(num>0) {
			int rem=num%10;
			rev=rev*10+rem;
			int n=num/=10;
		}
		if (rev==t) {
			System.out.print("Palindrome");
		}
		else {
			System.out.print("Not Palindrome");
		}
		sc.close();
		
		
	}

}
