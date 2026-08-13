package array;

import java.util.Scanner;

//binary search
public class sorted_array_target_element {

	public static int binary_search(int arr[],int tar) {
		
		int start=0,end=arr.length-1,mid=(start+end)/2;
		while(start<=end) {
			if(tar==arr[mid]) {
				return mid;
			}
			else if(tar<=arr[mid]) {
				end=mid-1;
				mid=(start+end)/2;
			}
			else if(tar>=arr[mid]){
				start=mid+1;
				mid=(start+end)/2;
			}
		}
		return -1;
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
		System.out.println(" the target element is ");
		System.out.println(binary_search(arr,tar));
	}
}
