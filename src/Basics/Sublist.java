package Basics;

import java.util.Arrays;
import java.util.List;

public class Sublist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String>list=Arrays.asList("a","b","c","d","e");
		List<String>sub=list.subList(1, 4);
		System.out.println(list);
		System.out.println(sub);
		sub.set(1, "Z");
		System.out.println(list);
		System.out.println(sub);
		

	}

}

