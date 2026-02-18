package Sets;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Maps09 {
	public static void occursMoreThan(String s){
		LinkedHashMap<String,Integer> lm = new LinkedHashMap<String,Integer>();
		String[] ar = s.split(" ");
		for(int i=0;i<ar.length;i++) {
			if(lm.containsKey(ar[i])) {
				int c = lm.get(ar[i]);
				lm.put(ar[i], c+1);
			}
			else {
				lm.put(ar[i], 1);
			}
		}
		
		Set<Entry<String, Integer>> entries = lm.entrySet();
		for(Entry<String, Integer> x:entries) {
			if(x.getValue()%2==0) {
				System.out.println(x);
			}
		}
		
		
	}
//fear leads to anger anger leads to hatred hatred leads to conflicts conflicts leads to suffering leads
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String s = scanner.nextLine();
		occursMoreThan(s);

	}

}
