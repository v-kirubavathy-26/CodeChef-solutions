import java.util.Scanner;
public class TenDigit {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enmter the String");
		String s = sc.nextLine();
		boolean t=true;
		if(s.length()!=10) {
			t=false;
		}
		for(int i=0;i<s.length();i++) {
			if(!Character.isDigit(s.charAt(i))) {
				t=false;
			}
		}
		if(t==true) {
			System.out.println("yes it is a valid mobile number");
		}
		else {
			System.out.println("No");
		}
		
	}

}
