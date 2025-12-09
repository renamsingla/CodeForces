package oct28;

import java.util.Scanner;

public class square {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int t= s.nextInt();
		while(t-->0) {
			int a= s.nextInt();
			int b= s.nextInt();
			int c= s.nextInt();
			int d= s.nextInt();
			if(a==b && b==c && c==d && d==a) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}

	}

}
