package practice_Collections;

import java.util.*;


public class Sorted_Squares {
	public static boolean issquare(int n) {
		int num=(int)Math.sqrt(n);
		return num*num==n;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer>list=Arrays.asList(1,4,9,7,16,25);
		List<Integer>arr=new ArrayList<>();
		for(int List:list) {
			if(issquare(List)) {
				arr.add(List);
				
				
			}
		}
		Collections.sort(arr);
		System.out.println("sorted squres --->"+arr);
		List<Integer>arr1=new ArrayList<>();
		int index=0;
		for(int List:list) {
			if(issquare(List)) {
				arr1.add(arr.get(index++));
			}
			else {
				arr1.add(List);
			
		}
		}
		System.out.println("final sorted squars without changing normal values-->"+arr1);
			
		
		

	}

}
