package Sets;
import java.util.HashMap;
import java.util.Set;
public class Maps04 {
	public static void main(String[] args) {
		HashMap<String , Integer> map = new HashMap<String , Integer>();
		HashMap<String , Integer> map2 = new HashMap<String , Integer>();
		map.put("India", 5000);
		map.put("China", 3000);
		map.put("Japan", 1000);
		map.put("USA", 500);
		map.put("UAE", 700);
		
		System.out.println(map);
		Set<String>keys=map.keySet();
		for(String x:keys)
		{
			//System.out.println(x);
			System.out.println(x+" "+map.get(x));
		}
		
   }
}
//Way of accessing the element present inside map(kEY SET)
//{USA=500, China=3000, Japan=1000, UAE=700, India=5000}
//USA 500
//China 3000
//Japan 1000             // OUTPUT //
//UAE 700
//India 5000


	