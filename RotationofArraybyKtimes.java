package tasks;

public class RotationofArraybyKtimes {
	public static void main(String[] args) {
		int nums[]= {1,2,3,4,5};
		int n=nums.length;
		int k=2;
		rev(nums,0,k);
		rev(nums,k+1,n-1);
		rev(nums,0,n-1);
		for(int i:nums) {
			System.out.print(i+" ");
		}
	}
	public static void rev(int nums[],int s,int e) {
		while(s<=e) {
			int temp=nums[s];
			nums[s]=nums[e];
			nums[e]=temp;
			s++;
			e--;
		}
	}
	

}
