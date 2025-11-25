package Basics;
import java.util.*;
import java.lang.reflect.Array;

public class List_Scratch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String>list=Arrays.asList("fruits","os","devices");
		ArrayList Alist=new ArrayList(list);
		
		List<String> arraylist=new ArrayList<>();
		arraylist.add("Apple");
		arraylist.add("Apple1");
		arraylist.add("Apple2");
		arraylist.add("Apple3");
		arraylist.add("Apple4");
		System.out.println(arraylist);
		String s=arraylist.get(3);
		System.out.println(s);
	arraylist.set(1, "banana");
	System.out.println(arraylist);
	arraylist.remove(1);
	boolean check=arraylist.contains("Apple");
	System.out.println(check);
		
		
		
		
		
		
	}

}
