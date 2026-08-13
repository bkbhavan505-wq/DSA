package dsa.string;
import java.util.Scanner;

public class longest_sub_string {
public static String longest_subString(String str) {
int start=0,end=0;
for(int i=0;i<str.length();i++) {
	int len1=ispallindrome(str,i,i);
	int len2=ispallindrome(str,i,i+1);
	int len=Math.max(len1, len2);
	if(len>end-start) {
		start=i-(len-1)/2;
		end=i+len/2;
	}
}
String res=str.substring(start,end+1);
System.out.println(res.length());
return res;
}
public static int ispallindrome(String str,int start,int end) {
	while (start>=0 && end<str.length() && str.charAt(start)==str.charAt(end)) {
	start--;end++;
	}
	return end-start-1;
}
public static void main(String[] args) {
	
	Scanner s=new Scanner(System.in);
	System.out.println("enter the string");
	String str=s.next();
	System.out.println(str);
	System.out.println(longest_subString(str));
}
}
