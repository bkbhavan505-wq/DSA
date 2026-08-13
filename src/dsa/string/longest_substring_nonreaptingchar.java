package dsa.string;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class longest_substring_nonreaptingchar {
	public static int non_repeating_substing(String str) {
		int max=0;
		
		for(int i=0;i<str.length();i++) {
			Set set=new HashSet();
			
			for (int j=i;j<str.length();j++) {
				
			if(set.contains(str.charAt(j))){
				
				break;

			}
			
			set.add(str.charAt(j));
			
			max=Math.max(max,j-i+1);
		}
		}
		return max;
	
	}
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the string");
		String str=s.next();
		System.out.println(str);
		System.out.println(non_repeating_substing(str));
	}
}
