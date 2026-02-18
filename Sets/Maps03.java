package Sets;

import java.util.HashMap;

public class Maps03 {
	public static void main(String[] args) {
		HashMap<String , Integer> map = new HashMap<String , Integer>();
		HashMap<String , Integer> map2 = new HashMap<String , Integer>();
		map.put("India", 5000);
		map.put("China", 3000);
		map.put("Japan", 1000);
		map.put("USA", 500);
		map.put("UAE", 700);
		
		System.out.println(map);
		
		System.out.println(map.get("India"));
		
		System.out.println(map.containsKey("India"));
		
		System.out.println(map.containsValue(5000));
		
		
    }
}
//continue...... some methods 
//7.get(object key)
//8.containsKey(object key)
//9.containValue(object value)

	