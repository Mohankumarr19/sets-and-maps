package Sets;
import java.util.HashMap;
public class Maps02 {
	public static void main(String[] args) {
		HashMap<String , Integer> map = new HashMap<String , Integer>();
		HashMap<String , Integer> map2 = new HashMap<String , Integer>();
		map.put("India", 5000);
		map.put("China", 3000);
		map.put("Japan", 1000);
		map.put("USA", 500);
		map.put("UAE", 700);
		
		System.out.println(map);
		
		System.out.println(map2);
		
		System.out.println(map2.isEmpty());
		
		map2.putAll(map);
		System.out.println(map2);
		
		//map.remove("China");
		System.out.println(map);
		
		System.out.println(map.remove("China"));//It return value of china
		
		System.out.println(map.size());
		
		map.clear();
		System.out.println(map);
		
	}

}
//Some methods can be used to fetch the data
//1.put(object key, object value)
//2.putAll(map m)
//3.remove(object key)
//4.clear()
//5.size() no of entry
//6.isEmty

	