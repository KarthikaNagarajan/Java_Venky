package Basics;

import java.util.ArrayList;
import java.util.List;

public class list2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list=new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(2);
		list.add(5);
		list.add(3);
		list.add(3);
		list.add(1);
		list.add(1);
		list.add(1);
		int count =0;
		
		for(int i=0;i<list.size();i++) {
			if(list.get(i)==2) {
				count+=1;
				
			}
		}
		System.out.println(count);
		

	}

}
