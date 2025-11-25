package practice_Collections;
import java.util.*;
public class Uniqueinparagrapg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str=" hello my name is venkatesh yadav";
		char[] Char=str.toCharArray();
		Set <Character> set=new HashSet<>();
		for(char CH:Char) {
			if(CH != ' ') {
				set.add(CH);
			}
		}
		System.out.println(set);
	
		

	}

}
