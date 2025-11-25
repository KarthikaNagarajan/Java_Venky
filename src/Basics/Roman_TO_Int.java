package Basics;
import java.util.*;

public class Roman_TO_Int {
	public static void main(String[] args) {
		String str="MCMIV";
		Map<Character,Integer>map=new HashMap<>();
		map.put('M',1000);
		map.put('C', 100);
		map.put('I',1);
		map.put('V',5);
		int total=0;
		
		for(int i=0;i<str.length();i++) {
			int current=map.get(str.charAt(i));
			if(i+1<str.length()) {
				int next=map.get(str.charAt(i+1));
				if(current < next) {
					total-=current;
					
			}
				else {
					total+=current;
				}
			
			}
			else {
				total+=current;
				System.out.println(total);
				
			}
			
		}
		
	}
	

}
