package Strings_Chars;

public class loop_check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Padakandla";
		String s1="";
		
		for(int i=0;i<s.length();i++) {
			System.out.println(s.charAt(i));
			
		}
		
		for(int i=s.length()-1;i>=0;i--) {
			s1+=s.charAt(i);
		}
		System.out.println("reverse string---->"+s1);

	}

}
