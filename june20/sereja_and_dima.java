package june20;

import java.util.Scanner;

public class sereja_and_dima {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int n= s.nextInt();
		int []arr=new int [n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int sereja=0;
		int dima=0;
		int i=0;
		int j=n-1;
		
		
		while(j>=i) {
			for(int turn=1;turn<=n;turn++) {
				if(turn%2==0) {
					if(arr[i]>arr[j]) {
						dima=dima+arr[i];
						i++;
					}else {
						dima=dima+arr[j];
						j--;
					}
				}else {
					if(arr[i]>arr[j]) {
						sereja=sereja+arr[i];
						i++;
					}else {
						sereja=sereja+arr[j];
						j--;
					}
				}
		}
		}
		System.out.println(sereja +" "+ dima);
		

	}

}
