package array;

import java.util.Scanner;
//Kadane's Algorithm
//Input:
//arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]


public class contiguous_subarray {
	public static int maximum_sum(int arr[]) {
		int current_no=arr[0];
		int sum=arr[0];
		int maxsum=arr[0];
		for(int i=1;i<arr.length;i++) {
			sum=Math.max(arr[i], sum+arr[i]);
			maxsum=Math.max(maxsum, sum);
		}
		
		
		return maxsum;
	}
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the size of the array");
		int size=scanner.nextInt();
		int arr[]=new int[size];
		System.out.println("enter the elements of the array");
		for(int i=0;i<size;i++) {
			arr[i]=scanner.nextInt();
		}
		System.out.println(" the maximum sum is ");
		System.out.println(maximum_sum(arr));
	}
}
