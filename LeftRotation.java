import java.util.Scanner;
public class LeftRotation {
	public static void main(System[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int rot=sc.nextInt();
		int[] a = new int[n];
		for (int i=0;i<n;i++) {
			a[i] = sc.nextInt();
			
		}
		for(int k=0;k<rot;k++) {
			int f=a[0];
			
		for(int i=0;i<n-1;i++) {
			a[i+1]=a[i];
			
		}

		a[n-1]=f;
			
			
		}
			

	}
}
