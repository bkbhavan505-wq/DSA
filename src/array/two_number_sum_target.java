package array;

import java.util.HashMap;
import java.util.Scanner;

public class two_number_sum_target {
	

	public static Object two_sum_target(int arr[],int tar) {
		HashMap<Integer, Integer> map= new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			int need=tar-arr[i];
			if(map.containsKey(need)){
				System.out.println(map.get(need) + " " + i);
				return null;	
			}
			else {
				map.put(arr[i],i);
			}
		}
		
		return "pair is not found";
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
		System.out.println(two_sum_target(arr,tar));
	}
}
