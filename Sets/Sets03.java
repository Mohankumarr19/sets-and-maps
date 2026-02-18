package Sets;
import java.util.TreeSet;
public class Sets03 {
	public static void main(String[] args) {
		TreeSet<Integer> set = new TreeSet<Integer>();
		set.add(30);
		set.add(20);
		set.add(80);
		set.add(10);
		set.add(60); 
		set.add(50);
		set.add(50);
		
		System.out.println(set);//treeset order is not maintained but is sorted in order
		
		for(Integer x:set)   //Autounboxing          int X:set    unboxing
		{
			System.out.println(x);//To remove the comma and sQuare brackets use for each loop
		}               //treeset order is maintained to print one line use print followed by space
	}
}



	