package Sets;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Maps06 {
//	mississippi
	public static void countCharacters(String s){
		LinkedHashMap<Character,Integer> hm = new LinkedHashMap<Character,Integer>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(hm.containsKey(ch)) {
				int c = hm.get(ch);
				hm.put(ch,c+1);
			}
			else {
				hm.put(ch, 1);
			}
		}
//		Set<Character>keys=hm.keySet();
//		for(Character x: keys) {
//			System.out.println(x);
//		}
		
		Set<Entry<Character,Integer>>entries=hm.entrySet();
		for(Entry<Character,Integer> x:entries) {
			System.out.print(x.getKey()+""+x.getValue());
		}
		
		
	}
	
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s = scanner.nextLine();
		countCharacters(s);
		
		
	//output
//		mississippi
//		m1i4s4p2
		
	}
}
//HashMap<String,Integer> hm = new HashMap<String,Integer>();
//hm.put("India", 500);
//hm.put("china", 800);
//hm.put("USA", 5000);
//hm.put("Russia", 600);
//hm.put("singapore", 500);
//System.out.println(hm);
//
////		Set keys=hm.keySet();
////		for( Object x:keys) {
////			System.out.println(x+" "+hm.get(x));
////		}
//
//Set<Entry<String,Integer>> entries=hm.entrySet();
//for(Entry<String,Integer> x:entries) {
//	System.out.println(x.getKey()+" "+x.getValue());
//}