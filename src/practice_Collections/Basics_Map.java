package practice_Collections;
import java.util.*;
public class Basics_Map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String, Integer>map1=new LinkedHashMap<>();
		map1.put("venkatesh", 1234);
		map1.put("charan", 12345);
		map1.put("mounika", 345);
		map1.put("karthika", 980);
		map1.put("yashodha", 356);
		System.out.println(map1.get("venkatesh"));
		System.out.println(map1.get(12345));
		boolean check1=map1.containsKey("12345");
		boolean check2=map1.containsValue("vall");
		System.out.println(check1);
		System.out.println(check2);
		Collection<Integer>values=map1.values();
		for(int num: values) {
			System.out.println(num);
		}

		
		

	}

}
