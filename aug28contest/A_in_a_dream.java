package aug28contest;

import java.util.Scanner;

public class A_in_a_dream {
//	public static boolean check(String str) {
//		int i=str.length()-1;
//		int k=0;
//		while(k<2) {
//			if(str.charAt(i)!=str.charAt(i-1)) {
//				return false;
//			}
//			i--;
//			k++;
//		}
//		return true;
//	}
//	
//	public static boolean goals(int a, int b,int i, int j, String str) {
//		if(str.length()>2 &&check(str)) {
//			return false;
//		}
//		if(i==a && j==b) {
//			return true;
//		}
//		if(i>a ||j>b) {
//			return false;
//		}
//		
//		boolean result1=goals(a,b,i+1,j,str+"R");
//		boolean result2= goals(a,b,i,j+1,str+"K");
//		boolean result= result1 ||result2;
//		
//		
//		return result;
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Scanner s= new Scanner(System.in);
//		int t=s.nextInt();
//		
//		while(t>0) {
//			int n=4;
//			int[]arr= new int[n];
//			for(int i=0;i<n;i++) {
//				arr[i]=s.nextInt();
//			}
//			
//			boolean result=goals(arr[0],arr[1],0,0,"");
//			int x=arr[2]-arr[0];
//			int y=arr[3]-arr[1];
//			boolean result2=goals(x,y,0,0,"");
//			
//			if(result && result2) {
//				System.out.println("YES");
//			}else {
//				System.out.println("NO");
//			}
//			t--;
//		}
//
//	}
	public static boolean feasible(int x, int y) {
        // In one half, can we arrange x and y with no 3 consecutive by the same team?
        int hi = Math.max(x, y), lo = Math.min(x, y);
        return hi <= 2 * lo + 2;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        while (t-- > 0) {
            int a = s.nextInt(), b = s.nextInt(), c = s.nextInt(), d = s.nextInt();
            int r2 = c - a, k2 = d - b;  // goals scored in the second half
            boolean ok = feasible(a, b) && feasible(r2, k2);
            System.out.println(ok ? "YES" : "NO");
        }
    }

}
