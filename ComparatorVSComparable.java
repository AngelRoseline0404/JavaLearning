package Learning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class Student implements Comparable<Student>{
	int age;
	String name;
	
	public Student(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}

	public int compareTo(Student that) {
		// TODO Auto-generated method stub
		if ((this.age) < (that.age)){
			return -1;
		}
		else {
			return 1;
		}
	}
	
}
class Example{
	public List<Integer> arrayList(int m, int row) {
		List<Integer> num = new ArrayList<Integer>();
		for ( int i=row; i>=1; i--) {
			int n=i*m;
			num.add(n);
		}
		return num;
	}
	
	public Comparator<Integer> comparatorInteger() {
		Comparator<Integer> comp = new Comparator<Integer>()
		{
			public int compare(Integer n1 , Integer n2) {
				if ((n1%10) < (n2%10)){
					return -1;
				}
				else {
					return 1;
				}
			}
		};
		return comp;
	}
	
	public List<Student> arrayList() {
		List<Student> stud = new ArrayList<Student>();
		stud.add(new Student(21, "Vijay"));
		stud.add(new Student(24, "Deepa"));
		stud.add(new Student(25, "Angel"));
		stud.add(new Student(50, "Selvan"));
		stud.add(new Student(49, "Jothi"));
		stud.add(new Student(77, "Mary"));
		return stud;
	}
	
	public Comparator<Student> comparatorClassInteger() {
		Comparator<Student> comp = new Comparator<Student>()
		{
			public int compare(Student s1, Student s2) {
				if ((s1.age) < (s2.age)){
					return -1;
				}
				else {
					return 1;
				}
			}
		};
		return comp;
	}
}
public class ComparatorVSComparable {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Example ex = new Example();
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the number to Multiply by ");
		int m = scan.nextInt();
		System.out.println("Enter the number of row");
		int row = scan.nextInt();
		List<Integer> nums = ex.arrayList(m,row);
		List<Student> studs = ex.arrayList();
		
		Comparator<Integer> comp = (n1 , n2) -> ((n1%10) < (n2%10)) ? -1 : 1;
		
		//Collections.sort(nums, ex.comparatorInteger());
		Collections.sort(nums, comp);
		System.out.println(nums);
		
		Comparator<Student> stud = (s1, s2) -> (s1.age < s2.age) ? -1 : 1;
		
		//Collections.sort(studs, ex.comparatorClassInteger());
		Collections.sort(studs, stud);
		//Collections.sort(studs);
		for ( Student s : studs)
			System.out.println(s);
		scan.close();
	}

}
