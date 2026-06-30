package tasks;

public class MoveZeroesToEnd {
	public static void main(String[] args) {
		int nums[]= {1,2,3,0,4,0,0,5,6,0};
		int c0=0;
		for(int i:nums) {
			if(i==0) {
				c0++;
				
			}
		}
		for(int i:nums) {
			if(i!=0) {
				System.out.print(i+" ");
			}
		}
		for(int i=0;i<c0;i++) {
			System.out.print(0+" ");
		}
		
	}

}
