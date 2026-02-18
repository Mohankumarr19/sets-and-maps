package Sets;
import java.util.LinkedHashSet;
import java.util.Scanner;
public class Sets04 {
	public static void removeDuplicateWord(String s)
	{
		LinkedHashSet<Character> set = new LinkedHashSet<Character>();
		for(int i=0;i<s.length();i++)
		{
			set.add(s.charAt(i));
			
		}
		System.out.println(set);
		
		String t="";
		for(Character x:set)
		{
			t=t+x;       //to reverse  t=x+t;       mississippi       output :misp
		}
		System.out.println(t);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		removeDuplicateWord(s);
	}
}
//TO remove the duplicate characters from the string and print them in insertion order
