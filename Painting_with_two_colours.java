import java.util.Scanner;

public class Painting_with_two_colours {
	public static boolean check(int[]arr) {
		int i=0;
		int j=arr.length-1;
		while(i<=j) {
			if(arr[i]!=arr[j]) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}
	
	public static String paint(int n, int a, int b, int[]arr, int x, int y) {
		for(int i=0;i<x;i++) {
			for(int j=0;j<y;j++) {
				while(i<a) {
					arr[i]=1;
					i++;
				}
				while(j<b) {
					arr[j]=2;
					j++;
				}
				if(check(arr)) {
					return "yes";
				}else {
					for(int k=0;k<arr.length;k++) {
						arr[k]=0;
					}
				}
			}
		}
		return "no";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int t=s.nextInt();
		while(t>0) {
			int n=s.nextInt();
			int a=s.nextInt();
			int b=s.nextInt();
			
			int[]arr=new int[n];
			
			int x=n-a+1;
			int y=n-b+1;
			
			String ans=paint(n,a,b,arr,x,y);
			System.out.println(ans);
			
			t--;
			
			
		
	}
	}

}
