package Sets;

import java.util.Collection;
import java.util.HashMap;
import java.util.Scanner;

public class Maps07 {
	public static void numberPairs(int[]ar){
		HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
		for(int i=0;i<ar.length;i++) {
			if(hm.containsKey(ar[i])) {
				int  c = hm.get(ar[i]);
				hm.put(ar[i], c+1);
			}
			else {
				hm.put(ar[i], 1);
			}
		}
		Collection<Integer> val = hm.values();
		int count=0;
		for(Integer x:val) {
			count=count+x%2;
		}
		System.out.println(count);
	}
//	10
//	3 1 7 7 1 7 7 1 4 3
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n=scanner.nextInt();
		int [] ar=new int[n];
		for(int i=0;i<ar.length;i++) {
			ar[i]=scanner.nextInt();
		}
		numberPairs(ar);
	}

}
