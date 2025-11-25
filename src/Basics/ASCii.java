package Basics;

public class ASCii {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch='u';
		System.out.println((int)ch);
		//Check if a character is uppercase, lowercase, digit, or special
		if(ch >=65 && ch<=90) {
			System.out.println("Char is uppercase letter");
		}
		else if(ch >=97 && ch<=122) {
			
			System.out.println("Char is lowercase letter");
		}
		
		else if(ch >=48 && ch<=57) {
			System.out.println("char is digit");
		
		}
		else {
			System.out.println("char is special character");
		}
		
		//Convert lowercase → uppercase using ASCII
		char ch1='v';
		System.out.println("Convert lowercase → uppercase using ASCII");
		System.out.println(ch1+"--> "+ (int)ch1);
		//Convert uppercase → lowercase
		char Char='H';
		System.out.println("Convert uppercase → lowercase");
		System.out.println(Char + "-->"+(int)Char);

	}                                                                                                  

}
