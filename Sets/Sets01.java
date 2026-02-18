package Sets;
import java.util.HashSet;
public class Sets01 {
	public static void main(String[] args) {
		HashSet set = new HashSet();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(40); 
		set.add(50.0f);
		set.add("Tap");
		
		System.out.println(set);
	}
}
//To print the data using hashset  and order is not maintained and duplicates are not allowed