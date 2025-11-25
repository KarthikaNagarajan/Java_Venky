package Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateSeperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3,4,2,3,7,8,9,9,10,1,13,19,18,18};
		
		Set<Integer>seen=new HashSet<Integer>();
		Set<Integer>duplicate=new HashSet<Integer>();
		List<Integer>nonduplicate=new ArrayList<>();
		for(int num:arr) {
			if(!seen.add(num)) {
				duplicate.add(num);
				
			}
		}
		for(int num:arr) {
			if(seen.contains(num) && !duplicate.contains(num)) {
				if(!nonduplicate.contains(num)) {
					nonduplicate.add(num);
					
				}
			}
		}
		System.out.println(duplicate);
		System.out.println(nonduplicate);
List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        
        // Convert List<Integer> to Integer[]
        Integer[] array = list.toArray(new Integer[0]);
        System.out.println();
		
	}
	
}
