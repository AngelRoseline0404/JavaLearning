package Learning;
class Employee{
	int id;
	String name;
	long salary;
}
class TypeOfArray{
	
	public void SingleDimensionalArray(int length) {
		int num[] = new int[length];
		// Get the array
		for ( int n=0; n<num.length; n++ ) {
			num[n] = (int)(Math.random() * 10);
		}
		// Print the array
		for ( int n=0; n<num.length; n++ ) {
			System.out.print(num[n] + " ");
		}
		System.out.println();
		for ( int n:num ) {
			System.out.print(n + " ");
		}
		System.out.println();
	}
	
	public void JaggedDimensionalArray(int rowLength, int columnLength[]) {
		int num[][] = new int[rowLength][];
		
		for ( int r=0; r<num.length; r++) {
			for (int c=0; c<columnLength.length; c++) {
				if (r==c) {
					num[r]=new int[columnLength[c]]; 
				}
			}
		}
		// Get the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				num[i][j] = (int)(Math.random() * 10);
			}
		}
		// Print the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				System.out.print(num[i][j] + " ");
			}
			System.out.println();
		}
		for ( int i[] : num ) {
			for ( int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}
	
	public void MultiDimensionalArray(int rowLength, int columnLength) {
		int num[][] = new int[rowLength][columnLength];
		// Get the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				num[i][j] = (int)(Math.random() * 10);
			}
		}
		// Print the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				System.out.print(num[i][j] + " ");
			}
			System.out.println();
		}
		for ( int i[] : num ) {
			for ( int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}
	
	public void ThreeDimensionalArray(int length,int rowLength, int columnLength) {
		int num[][][] = new int[length][rowLength][columnLength];
		// Get the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				for ( int k=0; k<num[i][j].length; k++) {
					num[i][j][k] = (int)(Math.random() * 10);
				}
			}
		}
		// Print the array
		for ( int i=0; i<num.length; i++ ) {
			for ( int j=0; j<num[i].length; j++) {
				for ( int k=0; k<num[i][j].length; k++) {
					System.out.print(num[i][j][k] + " ");
				}
			}
			System.out.println();
		}
		for ( int i[][] : num ) {
			for ( int j[] : i) {
				for ( int k : j) {
					System.out.print(k + " ");
				}
			}
			System.out.println();
		}
	}
}
public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee();
		emp1.id = 101;
		emp1.name = "Angel";
		emp1.salary = 300000;
		
		Employee emp2 = new Employee();
		emp2.id = 102;
		emp2.name = "Devika";
		emp2.salary = 350000;
		
		Employee emp3 = new Employee();
		emp3.id = 103;
		emp3.name = "Deepa";
		emp3.salary = 400000;
		
		Employee emp[]= new Employee[3];
		emp[0]=emp1;
		emp[1]=emp2;
		emp[2]=emp3;
		
		for ( Employee e : emp ) {
			System.out.println("Employee ID: "+ e.id +" Employee Name: "+ e.name +" Employee Salary: "+ e.salary);
		}
		
		TypeOfArray ta= new TypeOfArray();
		ta.SingleDimensionalArray(10);
		int length[]= {2,3,4};
		ta.JaggedDimensionalArray(3, length);
		ta.MultiDimensionalArray(3, 5);
		ta.ThreeDimensionalArray(2, 3, 3);
	}
}
