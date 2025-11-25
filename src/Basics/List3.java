package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class List3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>num=Arrays.asList(1,2,2,67,89,90,3);
		System.out.println(num);
		int max=Collections.max(num);
		int min=Collections.min(num);
		System.out.println("max :"+ max +" min :"+min);
		Collections.reverse(num);
		System.out.println(num);
		List<Integer>num2=Arrays.asList(1,2,2,67,89,100,3);
		
		//add two list
		List<Integer>list2=new ArrayList<>(num);
		list2.addAll(num2);
		System.out.println(list2);
		
		

	}

}
