package array;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

//tp find a duplicate in a array
public class hashset {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		boolean flag=false;int sample=0;
		System.out.println("enter the size of the array");
		int size=scanner.nextInt();
		Set<Integer> arr = new HashSet<Integer>(); 
		System.out.println("enter the elements of the array");
		for(int i=0;i<size;i++) {
			sample=scanner.nextInt();
			if(arr.contains(sample)) {
				flag=true;		
		}
			arr.add(sample);
		}
		
		System.out.println("the result is ");
		System.out.println(flag);
}
}
