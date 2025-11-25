package Basics;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>num=Arrays.asList(1,2,2,2,4,4,5,5,6,7,7,8,9);
		Set<Integer>unique=new HashSet<>();
		Set<Integer>duplicate=new HashSet<>();
		for(int numbers:num) {
			if(!unique.add(numbers)) {
				duplicate.add(numbers);
			}
			
	}
		
		Set<Integer>nonduplicate=new HashSet<>(num);
		nonduplicate.removeAll(duplicate);
		System.out.println(duplicate);
		System.out.println(nonduplicate);
	}

}
