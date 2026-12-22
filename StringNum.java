import java.util.Scanner;
public class StringNum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		
		boolean t=true;
		for(int i=0;i<s.length();i++) {
			if(!Character.isDigit(s.charAt(i))) {
				t = false;
			}
			
		}
		if(t==true) {
			System.out.println("YES it contains only digits");
		}
		else {
			System.out.println("NO 	it doesn't contains digits");
		}
		
		
	}

}
