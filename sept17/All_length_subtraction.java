package sept17;

import java.util.Scanner;

public class All_length_subtraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		
		int t=s.nextInt();
		while(t-->0) {
			int n= s.nextInt();
			int[]arr=new int[n];
			
			int max=Integer.MIN_VALUE;
			int idx=-1;
			
			for(int i=0;i<n;i++) {
				arr[i]=s.nextInt();
				max=Math.max(max, arr[i]);
				if(max==arr[i]) {
					idx=i;
				}
			}
			
			int j=idx;
			int k=idx;
			while(j<=k && j>=0 && k<n) {
				for(int i=j;i<=k;i++) {
					arr[i]=arr[i]-1;
					
				}
				if(j-1>=0 && arr[j]==arr[j-1]) {
					j--;
				}else if(k+1<n && arr[k]==arr[k+1]) {
					k++;
				}else {
					break;
				}
			}
			for(int i=0;i<n;i++) {
				if(arr[i]!=0) {
					System.out.println("NO");
					break;
				}
				if(i+1==n && arr[i]==0) {
					System.out.println("YES");
				}
			}
			
		}

	}

}
