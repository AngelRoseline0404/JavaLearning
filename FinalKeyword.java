package Learning;
//final class CTC{
class CTC{
	final public void baseSalary() {
		System.out.println("CTC: 450000");
	}
	public void increment() {
		System.out.println("Increment: 20000");
	}
}
class Apprasial extends CTC{
	/*
	public void baseSalary() {
		System.out.println("CTC: 450000");
	}
	*/
	public void increment() {
		System.out.println("Increment: 50000");
	}
}
public class FinalKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Apprasial obj = new Apprasial();
		obj.baseSalary();
		obj.increment();
		
		final int id = 30929;
		System.out.println(id);
	}

}
