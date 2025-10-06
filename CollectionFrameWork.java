package Learning;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class FrameWork{
	public void arrayList(int m, int row) {
		//Collection<Integer> num = new ArrayList<Integer>();
		List<Integer> num = new ArrayList<Integer>();
		for ( int i=1; i<=row; i++) {
			int n=i*m;
			num.add(n);
		}
		
		for ( int i=row; i>=1; i--) {
			int n=i*m;
			num.add(n);
		}
		
		for (int n : num) {
			System.out.println(n);
		}
		
		System.out.println(num);
		System.out.println(num.toString());
		System.out.println(num.size());
		System.out.println(num.indexOf(3));
	}
	
	public void hashSet(int m, int row) {
		//Collection<Integer> num = new ArrayList<Integer>();
		Set<Integer> num = new HashSet<Integer>();
		for ( int i=1; i<=row; i++) {
			int n=i*m;
			num.add(n);
		}
		
		for ( int i=row; i>=1; i--) {
			int n=i*m;
			num.add(n);
		}
		
		for (int n : num) {
			System.out.println(n);
		}
		
		System.out.println(num);
		System.out.println(num.toString());
		System.out.println(num.size());
	}
	
	public void treeSet(int m, int row) {
		//Collection<Integer> num = new ArrayList<Integer>();
		Set<Integer> num = new TreeSet<Integer>();
		for ( int i=1; i<=row; i++) {
			int n=i*m;
			num.add(n);
		}
		
		for ( int i=row; i>=1; i--) {
			int n=i*m;
			num.add(n);
		}
		
		for (int n : num) {
			System.out.println(n);
		}
		
		System.out.println(num);
		System.out.println(num.toString());
		System.out.println(num.size());
	}
	
	public void iteratorCollection(int m, int row) {
		//Collection<Integer> num = new ArrayList<Integer>();
		Collection<Integer> num = new TreeSet<Integer>();
		for ( int i=1; i<=row; i++) {
			int n=i*m;
			num.add(n);
		}
		
		for ( int i=row; i>=1; i--) {
			int n=i*m;
			num.add(n);
		}
		
		Iterator<Integer> it = num.iterator();
		
		for (int n : num) {
			System.out.println(n);
		}
		
		System.out.println(num);
		System.out.println(num.toString());
		System.out.println(num.size());
		
		while (it.hasNext())
			System.out.println(it.next());
	}
	
	public void hashMap_hashTable() {
		Map<String, Integer> Rating = new HashMap<>();
		
		Rating.put("Partially Meets", 2);
		Rating.put("Meet the expectation", 3);
		Rating.put("Exceeds", 4);
		Rating.put("Outstanding", 5);
		
		System.out.println(Rating.keySet());
		for (String key : Rating.keySet()) {
			System.out.println(Rating.get(key));
		}
		System.out.println(Rating);
		System.out.println(Rating.size());
	}
}

public class CollectionFrameWork {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FrameWork fw = new FrameWork();
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the number to Multiply by ");
		int m = scan.nextInt();
		System.out.println("Enter the number of row");
		int row = scan.nextInt();
		
		fw.arrayList(m,row);
		fw.hashSet(m,row);
		fw.treeSet(m,row);
		fw.iteratorCollection(m,row);
		fw.hashMap_hashTable();
		scan.close();
	}

}
