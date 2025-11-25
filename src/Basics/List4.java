package Basics;

import java.util.*;

public class List4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>num=Arrays.asList(1,2,2,2,4,5,5,7,8);
		List<Integer>arrlist=new ArrayList<>();
		for(int nums:num) {
			if(!arrlist.contains(nums)) {
				arrlist.add(nums);
				
			}
		}
		System.out.println(arrlist);
	
		

	}

}
