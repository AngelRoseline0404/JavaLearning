package Learning;

class Computer{
	public void show() {
		System.out.println("Computer Show");
	}
	
}
class Lap extends Computer{
	public void show() {
		System.out.println("Laptop Show");
	}
}
class Sys extends Computer{
	public void show() {
		System.out.println("System Show");
	}
}
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computer obj = new Computer();
		obj.show();
		
		obj = new Lap();
		obj.show();
		
		obj = new Sys();
		obj.show();
	}
}
