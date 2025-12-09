package may1;

public class for_kth_root_find_x {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int N= 143;
		int hi= N;
		int k= 3;
		int i=1;
		int ans=0;

		while(i<=hi) {
			int mid= (i+hi)/2;
			if(Math.pow(mid, k)<=N) {
				 ans= mid;
				 i= mid+1;
			}else  {
				hi= mid-1;
			}
		}
		System.out.println(ans);

	}

}
