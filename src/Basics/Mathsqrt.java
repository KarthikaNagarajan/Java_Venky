package Basics;

import java.util.Arrays;
import java.util.*;

public class Mathsqrt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>list=Arrays.asList(25,5,9,16,37,4);
		List<Integer>list1=new ArrayList<>();
		List<Integer>list2=new ArrayList<>();
		for(int List:list) {
			int num=(int)Math.sqrt(List);
			if(num*num==List) {
				list1.add(List);
				
			}
		}
		
		Collections.sort(list1);
		System.out.println(list1);
		int index=0;
		for(int List:list) {
			int num=(int)Math.sqrt(List);
			if(num*num==List) {
				list2.add(list1.get(index++));
				
				
			}
			else {
				list2.add(List);
			}
		}
		System.out.println(list2);
		

	}

}
