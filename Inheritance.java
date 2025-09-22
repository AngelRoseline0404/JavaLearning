package Learning;

class Salary{
	
	public int getSalary(String level) {
		switch(level) {
		case "Entry":
			return 400000;
		case "Mid":
			return 800000;
		case "Advance":
			return 1200000;
		}
		return 0;
	}
}

class Increment extends Salary{
	
	public int getIncrement(int percentage) {
		switch(percentage) {
		case 7:
			return 10000;
		case 8:
			return 20000;
		case 9:
			return 30000;
		}
		return 0;
	}
}

public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Increment inc = new Increment();
		int salary=inc.getSalary("Entry");
		int increment=inc.getIncrement(7);
		
		System.out.println("Salary: " + salary );
		System.out.println("Increment: " + increment );
	}

}
