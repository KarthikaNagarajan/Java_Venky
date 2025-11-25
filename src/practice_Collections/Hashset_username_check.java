package practice_Collections;

import java.util.*;

public class Hashset_username_check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String>set=new HashSet<>();
		set.add("Venkatesh");
		set.add("charan");
		set.add("mounik");
		String str="charan";
		boolean Boolean=true;
		
		for(String str1:set) {
			if(str1==str) {
				Boolean=false;
			}
			set.add(str1);
			
		}
		if(Boolean) {
			System.out.println("user name not exist");
		}
		else {
			System.out.println("username  exist");
		}
		

	}

}
