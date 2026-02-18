package Sets;
import java.util.LinkedHashSet;
public class Sets02 {
	public static void main(String[] args) {
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(40);
		set.add(40); 
		set.add(50);
		set.add(60);
		
		System.out.println(set);//linkedHashset order is maintained
		
		for(Integer x:set)
		{
			System.out.println(x);//To remove the comma and sQuare brackets use for each loop
		}               //linkedHashset order is maintained to print one line use print followed by space
	}
}


	