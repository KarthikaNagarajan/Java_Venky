package practice_Collections;

import java.util.*;

public class Find_unique_characters_paragraph {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        String paragraph = "Hello world, Java is awesome!";
        char[] ch=paragraph.toLowerCase().toCharArray();
        Set<Character>set=new LinkedHashSet<>();
        for(char Char:ch) {
        	if(Character.isLetter(Char)) {
        		set.add(Char);
        	}
        }
        System.out.println(set);

	}

        

}

