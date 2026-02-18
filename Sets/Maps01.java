package Sets;

import java.util.HashMap;

public class Maps01 {

	public static void main(String[] args) {
		HashMap<String , Integer> map = new HashMap<String , Integer>();
		map.put("India", 5000);
		map.put("China", 3000);
		map.put("Japan", 1000);
		map.put("USA", 500);
		map.put("UAE", 700);
		System.out.println(map);
		
	}

}
//MAP is collection of key value pair has three class 1.hashmap  2. linkedhashmap  3.treemap
//To remove the yellow color warnings to add generics passed two values (string and integer)
//FOR each loop is not used 