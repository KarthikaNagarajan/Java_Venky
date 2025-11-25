package Basics;

import java.util.Arrays;

public class Ascii2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Print ASCII value of each character in a string
		String str="Venkuu";
		char[] Char=str.toCharArray();
		for(int i=0;i<Char.length;i++) {
			System.out.println((int)str.charAt(i));
		}
		//Print A–Z using ASCII
		System.out.println("Print A–Z using ASCII");
		for(int i=65;i<=90;i++) {
			
			System.out.println((char)i);
		}
		System.out.println("Sort a string based on ASCII");
		String str1="VenAku";
		char[] ch1=str1.toCharArray();
		Arrays.sort(ch1);
		System.out.println(ch1);
		
		
		
	}

}
