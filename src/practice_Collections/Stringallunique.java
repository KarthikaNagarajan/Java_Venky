package practice_Collections;
import java.util.*;
public class Stringallunique {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Detect if a string has all unique characters using HashSet.
		
			
		String str="abcdde";
		char[] ch=str.toCharArray();
		boolean unique=true;
		Set<Character>set=new HashSet<>();
		
		for(char ch1:ch) {
			if(set.contains(ch1)) {
				unique=false;
				
			}
			set.add(ch1);
			
			
		}
		if(unique== true) {
			System.out.println("it is uniqye");
		}
		else {
			System.out.println("notunique");
		}

}
}
