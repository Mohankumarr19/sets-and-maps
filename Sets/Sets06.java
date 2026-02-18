package Sets;
import java.util.Scanner;
import java.util.TreeSet;
public class Sets06 {
	public static void removeDuplicateURL(String s)
	{
		TreeSet<String> set = new TreeSet<String>();
		String [] ar=s.split(",");
		for(int i=0;i<ar.length;i++)
		{
			set.add(ar[i]);
		}
		//System.out.println(set);  //output:[www.fb.com, www.google.com, www.insta.com, www.tap.com]
		for(String url:set)
		{
			System.out.println(url);
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s=scanner.nextLine();
		removeDuplicateURL(s);
	
	}//TREESET can store homogeneous type of data
}
//INPUT:  www.google.com,www.fb.com,www.tap.com,www.insta.com,www.fb.com
//www.fb.com
//www.google.com
//www.insta.com                  OUTPUT
//www.tap.com
//String containing multiples URL'S' sepatated by comma program to remove all duplicate urls print uniqe url 
//lexicographical order(Alaphabet order).

