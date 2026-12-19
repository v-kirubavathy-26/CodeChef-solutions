import java.util.Scanner;
public class Reversedigit {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the digit:");
		int num = sc.nextInt();
		
		int rev=0;
		while(num>0) {
			int rem = num%10;
			rev = rev*10+rem;
			int n=num/=10;
		}
		System.out.println("Reverse Digit:" +rev);
		sc.close();
		
				
	}

}
