package Basics;

public class Palindrome {
	public static void main(String[] args) {
		String str="Venkatesh";
		StringBuilder sb=new StringBuilder();
		for(int i=str.length()-1;i>=0;i--) {
			sb.append(str.charAt(i));
			
			
		}
		String rev=sb.toString();
				System.out.println(rev);
;	}

}
