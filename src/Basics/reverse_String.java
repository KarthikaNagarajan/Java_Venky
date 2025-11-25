package Basics;

public class reverse_String {
	public static void main(String[] args) {
		String str="madaM";
		String sb=new StringBuilder(str).reverse().toString();
		if(sb.equalsIgnoreCase(str)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
	}
		

}
