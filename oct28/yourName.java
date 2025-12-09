package oct28;

import java.util.Scanner;

public class yourName {
	
	public static void check(boolean[]arr, String str, String l) {
		for(int i=0;i<l.length();i++) {
			char ch= l.charAt(i);
			for(int j=0;j<str.length();j++) {
				 char ch2= str.charAt(j);
				 if(ch==ch2 && arr[j]==false) {
					 arr[j]=true;
					 break;
				 }
				 if(j+1==str.length()) {
					 System.out.println("NO");
					 return;
				 }
			}
		}
		System.out.println("YES");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int t= s.nextInt();
		while(t-->0) {
			int n= s.nextInt();
			String str= s.next();
			String l= s.next();
			
			boolean []arr= new boolean[str.length()];
			check(arr,str,l);
		}

	}

}
