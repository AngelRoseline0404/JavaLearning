package Learning;

@FunctionalInterface
/*
interface Computers{
	void serial();
}

interface Computers{
	void serial(int number);
}
*/
interface Computers {
    int sum(int number1, int number2);
}

public class FunctionalInterfaceNew {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		Computers obj1 = new Computers() {
			public void serial() {
				System.out.println("Serial Number");
			}
		};	//Anonymous Inner Class
		obj1.serial();
		
		Computers obj2 = () -> System.out.println("Serial Number");	// Lambda Expression
		obj2.serial();
		
		Computers obj1= new Computers() {
			public void serial(int number) {
				System.out.println("Serial Number " + number);
			}
		};	//Anonymous Inner Class
		obj1.serial(30929);
		
		Computers obj2 = (number) -> System.out.println("Serial Number " + number);	// Lambda Expression
		obj2.serial(30929);
		
		Computers obj3 = number -> System.out.println("Serial Number " + number);	// Lambda Expression
		obj3.serial(30929);
		*/
		Computers obj1= new Computers() {
			public int sum(int number1, int number2) {
				 return number1+number2;
			}
		};	//Anonymous Inner Class
		System.out.println("Anonymous Inner Class: " + obj1.sum(10, 20));
		
		Computers obj2 = (int number1, int number2) -> 
		{
			return number1+number2;	// Lambda Expression
		};
		System.out.println("Lambda (full syntax): " + obj2.sum(10, 20));
		
		Computers obj3 = (number1,number2) -> number1+number2;	// Lambda Expression
		System.out.println("Lambda (short form): " + obj3.sum(10, 20));
	}

}
