package tasks;

public class SecondLargest {
	public static void main(String[] args) {
		int nums[]= {1,2,5,6,2,3,4,7,9};
		int max=Integer.MIN_VALUE;
		int secmax=-1;
		for(int i:nums) {
			if(i>max) {
				int temp=max;
				max=i;
				secmax=temp;
				
			}
		}
		System.out.println(secmax);
	}

}
