package Strings_Chars;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Venkatesh";
		String str1="";
		int num=str.length();
		System.out.println(num);
		for(int i=num-1;i>=0;i--) {
			str1+=str.charAt(i);
			
			
		}
	
		System.out.println("Orginal string---->"+str);
		System.out.println("reverse String----->"+str1);

	}

}
