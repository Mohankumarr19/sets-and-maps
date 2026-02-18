package Sets;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.TreeSet;

public class Sets08 {
	
	
	public static void removeDuplicates(String s){
		
		TreeSet<Character> h = new TreeSet<Character>();
		for(int i=0;i<s.length();i++) {
			h.add(s.charAt(i));
		}
		String t="";
		for(Character x:h) {
			t=x+t;;
		}
		System.out.println(t);
	}
//	mississippi
	
	
	public static void removeDuplicate(int []ar){
		
		TreeSet<Integer> l = new TreeSet<Integer>();
		for(int i=0;i<ar.length;i++) {
			l.add(ar[i]);
		}
		for(Integer x: l) {
			System.out.println(x);
		}
	}
	public static void removeDuplicatesURL(String s){
		
		LinkedHashSet<String> t = new LinkedHashSet<String>();
		String[] ar = s.split(" ");
		for(int i=0;i<ar.length;i++) {
//			String[] urla = ar[i].split("\\.");
//			t.add(urla[0]);
			t.add(ar[i]);
		}
		for(String x:t) {
			System.out.print(x+" ");
		}
	}
//	www.google.com,www.fb.com,www.insta.com,www.google.com,www.tap.com,www.fb.com

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
//		String s = scanner.nextLine();
//		
//		removeDuplicates(s);
//		int n = scanner.nextInt();
//		int[] ar=new int[n];
//		for(int i=0;i<ar.length;i++) {
//			ar[i]=scanner.nextInt();
//		}
//		removeDuplicate(ar);
		String s = scanner.nextLine();
		removeDuplicatesURL(s);
//		fear leads to anger anger leads to hatred hatred leads to conflicts leads to suffering
		
		
		
		
	}

	
}
//TreeSet<Integer> h = new TreeSet<Integer>();
//h.add(10);
//h.add(30);
//h.add(20);
//h.add(10);
//h.add(50);
//h.add(40);
//for(Object x:h) {
//	System.out.println(x);
//}