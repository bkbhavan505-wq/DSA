package array;
import java.util.Scanner;

//siliding window
public class maximum_sum_3 {
	
	public static Object maximum_sum(int arr[],int k) {
		
		int max=0;
		for(int i=0;i<k;i++) {
		   max=max+arr[i];
		}
		int sum=max;
		for(int i=k;i<arr.length;i++) {
			max=max-arr[i-k]+arr[i];
			 sum=Math.max(max, sum);
		}
		return sum;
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
	System.out.println("enter the K value");
	int k=scanner.nextInt();
	System.out.println(" the maximum sum is ");
	System.out.println(maximum_sum(arr,k));
}
}
