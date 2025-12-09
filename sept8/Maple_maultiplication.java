package sept8;

import java.util.Scanner;

public class Maple_maultiplication {
	public static int gcd(int a,int b) {
		if(b==0) {
			return a;
		}
		return gcd(b,a%b);
	}
	
	public static int lcm(int a, int b) {
		
		return (a/gcd(a,b))*b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int t= sc.nextInt();
		while(t!=0) {
			int a= sc.nextInt();
			int b=sc.nextInt();
			int op=0;
			
			if(a==b) {
				System.out.println("0");
			}else {
				int lcmval=lcm(a,b);
				int factorA=lcmval/a;
				int factorB= lcmval/b;
				
				if(factorA==1 || factorB==1) {
					System.out.println("1");
				}else {
					System.out.println("2");
				}
			}
			
			
			
			t--;
		}

	}

}
