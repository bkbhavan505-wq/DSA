package array;

import java.util.Scanner;

//two pointers
public class two_pairs_sum {

	public static boolean two_pointers(int arr[],int tar) {
		int sum=0;
		int i=0;
		int j=arr.length-1;
		while(i<j) {
			sum=arr[i]+arr[j];
			if(sum<tar) {
				i++;
			}
			else if(sum>tar) {
				j--;
			}
			else {
				return true;
			}
		}
		return false;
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
		System.out.println("enter the target value");
		int tar=scanner.nextInt();
		System.out.println(" the maximum sum is ");
		System.out.println(two_pointers(arr,tar));
	}
}
