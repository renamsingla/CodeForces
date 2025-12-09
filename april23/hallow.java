package april23;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class hallow {
	
	public static int sumofarr(int[]arr){
		int sum=0;
		for(int i=0;i<=arr.length-1;i++){
			sum+=arr[i];
		}
		return sum;
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			Scanner s= new Scanner(System.in);
			int c= s.nextInt();
			int n= s.nextInt();
			ArrayList<Integer> brr= new ArrayList();
			int[]arr= new int[n];
			
			for(int i= 1; i<n;i++){
				arr[i]=s.nextInt();
			}
			Arrays.sort(arr);
			
			int sum=sumofarr(arr);
			
				int i=1;
				int j=n;
				while(j>=i) {
					if(sum%c==0) {
						for(int r=i;r<j;r++) {
							brr.add(r);
							System.out.print(r);
							System.out.print(" ");
						}
						
						break;
					}else if(sum%c <= n/2) {
							i++;
							sum-= arr[i];
					}else if(sum%c > n/2){ 
							j--;
							sum-= arr[j];
					}else {
						System.out.println("no sweets");
					}
				}
				
			
			
	}

}
