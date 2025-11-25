package practice_Collections;
import java.util.*;
import java.util.Map.Entry;
public class Maps_count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,Integer>map=new LinkedHashMap<>();
		List<String>list=Arrays.asList("venkatesh","venkatesh","charan","karthi","mounika","charan");
		
		for(String str:list) {
			map.put(str, map.getOrDefault(str, 0)+1);
			
		}
		System.out.println(map);
		
		
		for(Entry<String, Integer> map1:map.entrySet()) {
			if(map1.getValue()==1) {
				System.out.println(map1.getKey());
				
				
			}
			
			
		}
		Map<String,Integer>map2=new LinkedHashMap<>();
		map2.put("venkatesh", 1234);
		map2.put("charan", 12345);
		map2.put("mounika", 345);
		map2.put("karthika", 980);
		map2.put("yashodha", 356);
		map2.putAll(map);
		
		

	}

}
