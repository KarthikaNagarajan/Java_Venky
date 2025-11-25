package practice_Collections;
import java.util.*;
public class sortlist {
	public static void main(String[] args) {
		List<String>list1=Arrays.asList("Apple","Banana","Zirafee","Guava");
		List<String>list=new LinkedList<>(list1);
		Collections.sort(list);
		System.out.println(list);
		f
		List<String>list2=new LinkedList<>(list1);
		Collections.sort(list2,Collections.reverseOrder());
		System.out.println(list2);
		
		
	}

}
