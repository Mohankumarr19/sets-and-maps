package Sets;
import java.util.Scanner;
import java.util.TreeSet;
public class Sets05 {
	public static void removeDulicateElement(int[] arr)
	{
		TreeSet<Integer> set = new TreeSet<Integer>();
		for(int i=0;i<arr.length;i++)
		{
			set.add(arr[i]);
			
		}
		System.out.println(set);
		for(int x:set)
		{
			System.out.print(x+" ");
		}
		
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int n = scanner.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = scanner.nextInt();
		}
		removeDulicateElement(arr);
	}
}
//10    Remove the all duplicate elements present in the array and print them in increasing order
//2 4 3 9 6 7 5 3 4 9
//[2, 3, 4, 5, 6, 7, 9]
//2 3 4 5 6 7 9 
