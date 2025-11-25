package practice_Collections;
import java.util.*;

public class common_elements_between_two_Sets {
	public static void main(String[] args) {
		Set<Integer>first=new HashSet<>();
		first.add(1);
		first.add(2);
		first.add(3);
		first.add(4);
		first.add(5);
		first.add(9);
		Set<Integer>second=new HashSet<>();
		second.add(1);
		second.add(2);
		second.add(3);
		second.add(49);
		second.add(77);
		second.add(12);
		second.retainAll(first);
		System.out.println(first);
		System.out.println(second);
		
		
	}
	

}
