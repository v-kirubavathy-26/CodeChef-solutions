import java.util.Scanner;
public class Arpro {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int t=sc.nextInt();
		int a[]=new int[n];
		
	    boolean found=false;
		for (int i=0;i<n;i++) {
			a[i]=sc.nextInt();
			
			
			if(t==a[i]) {
				System.out.println("index of:" +i);
				System.out.println("position of:" i+1);
			}
			
			
					
		}
		if(found==false) {
		    System.out.println("Not found");
		}
		
		
		
	}

}


