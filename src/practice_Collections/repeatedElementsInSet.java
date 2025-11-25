package practice_Collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class repeatedElementsInSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<String>set1=new HashSet<>();
		set1.add("Apple");
		set1.add("Banana");
		set1.add("Kiran");
		set1.add("mango");
		set1.add("Mouse");
		Set<String>set2=new HashSet<>();
		set2.add("pen");
		set2.add("stick");
		set2.add("laptop");
		set2.add("phone");
		set2.add("Mouse");
		set2.add("Apple");
		Set <String>set3=new LinkedHashSet<>(set2);
		set3.retainAll(set1);
		System.out.println(set3);
		

	}

}
