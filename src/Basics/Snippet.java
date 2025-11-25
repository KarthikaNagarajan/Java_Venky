package Basics;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Snippet {
	List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
	        
	        // Convert List<Integer> to Integer[]
	        Integer[] array = list.toArray(new Integer[0]);

			public static void main(String[] args) {
				Collections.reverse(list);
			}
}

