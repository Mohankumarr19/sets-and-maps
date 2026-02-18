package Sets;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;
public class Maps05 {
	public static void main(String[] args) {
		HashMap<String , Integer> map = new HashMap<String , Integer>();
		HashMap<String , Integer> map2 = new HashMap<String , Integer>();
		map.put("India", 5000);
		map.put("China", 3000);
		map.put("Japan", 1000);
		map.put("USA", 500);
		map.put("UAE", 700);
		
		System.out.println(map);
		Set<Entry<String,Integer>>entries=map.entrySet();
		for(Entry<String,Integer>x:entries)
		{
			System.out.println(x.getKey()+" "+x.getValue());
			//System.out.println(x);
		}
		
   }
}
//Way of accessing the element present inside map(ENTRY SET)
//{USA=500, China=3000, Japan=1000, UAE=700, India=5000}
//USA 500
//China 3000
//Japan 1000             // OUTPUT //
//UAE 700
//India 5000


	