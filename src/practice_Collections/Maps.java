package practice_Collections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Maps {

    public static void main(String[] args) {
        
        List<String> list = Arrays.asList("charan", "kiran", "ravves", "karthi", "charan", "kiran", "ravves");
        
        Map<String, Integer> map = new HashMap<>();
        Map<Character, Integer> map1 = new LinkedHashMap<>();
        for(String str:list) {
        	map.put(str, map.getOrDefault(str, 0)+1);
        	
        }
        
        System.out.println(map.entrySet());
        
        
        String str1="helloworld";
        char []ch=str1.toCharArray();
        for(char ch2:ch) {
        	map1.put(ch2, map1.getOrDefault(ch2, 0)+1);
        }
        System.out.println(map1.entrySet());
        
        
    }
}
