package Basics;

import java.util.*;

public class List5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list=Arrays.asList(1,2,3,4,5);
		
		System.out.println(list);
		List <Integer>arr=new LinkedList<>(list);
		
		List <Integer>arr1=new LinkedList<>();
		int  n=1;
		

		for(int i=0;i<=n;i++) {
			arr1.add(list.get(i));
			
			
		}
		System.out.println(arr1);
		arr.removeAll(arr1);
		System.out.println(arr);
		arr.addAll(arr1);
		
		System.out.println(arr);
		
		

	}

}
