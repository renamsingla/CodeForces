package april21;

import java.util.Scanner;

public class codeforce318A {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s= new Scanner(System.in);
		int n= s.nextInt();
		int[]cards= new int [n];
		int seraja=0;
		int dima=0;
		int j=0;
		int k= n-1;
		for(int i=0;i<cards.length;i++) {
			cards[i]=s.nextInt();
		}
		boolean serajaturn= true;
		
		while(j<=k){
		if(serajaturn) {
			if(cards[j]<cards[k]) {
				seraja= seraja+cards[k];
				k--;
			}else {
				seraja= seraja+cards[j];
				j++;
			}
		}else {
			
			if(cards[j]<cards[k]) {
				dima= dima+ cards[k];
				k--;
			}else {
				dima= dima+ cards[j];
				j++;
			}
			
			
		}
		serajaturn=!serajaturn;
		}
		
		System.out.println(seraja +" "+ dima);
		
		

	}

}
