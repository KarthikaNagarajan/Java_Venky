package practice_Collections;

import java.util.*;

public class Removeduplicatesfromlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>num=Arrays.asList(1,2,3,3,3,5,5,59,8,7);
		Set<Integer>unique=new HashSet<>();
		Set<Integer>duplicate=new HashSet<>();
		for(int nums:num) {
			if(!unique.add(nums)) {
				duplicate.add(nums);
				
			}
				
		}
		
		System.out.println(duplicate);
		
		List<Integer>orginal=new ArrayList<>(num);
		
		orginal.removeAll(duplicate);
		System.out.println(orginal);

	}

}
