import java.util.Scanner;
public class Sumofdigits {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the digit:");
	int num = sc.nextInt();
	int sum=0;
	int product=1;
	
	while(num>0) {
		int rem=num%10;
		int n=num/=10;
		sum=sum+rem;
		product=product*rem;
		
		
		
	}
	System.out.println("Sum " +sum);
	System.out.println("Product " +product);
	sc.close();
		
	}
	
	

}
