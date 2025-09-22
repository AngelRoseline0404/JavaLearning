package Learning;

class OS{
	public OS() {
		System.out.println("OS");
	}
	public OS(int n) {
		System.out.println("OS "+ n);
	}
	
	public void show() {
		System.out.println("Identified the OS");
	}
}
class Windows extends OS{
	public Windows() {
		super();
		System.out.println("Windows");
	}
	public Windows(int n) {
		this();
		//super(n);
		System.out.println("Windows "+ n);
	}
}

class Laptop{
	private String brand;
	private int intel;
	
	// default constructor
	public Laptop() {
		brand = "Lenova";
		intel = 5;
	}
	
	// parameterized constructor
	public Laptop(String brand,int intel) {
		this.brand = brand;
		this.intel = intel;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public int getIntel() {
		return intel;
	}
}

public class Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Laptop lap = new Laptop();
		Laptop lap1 = new Laptop("Fujitsu",5);
		
		System.out.println("Brand: "+ lap.getBrand() +" Intel Core: "+ lap.getIntel());
		System.out.println("Brand: "+ lap1.getBrand() +" Intel Core: "+ lap1.getIntel());
		
		Windows win = new Windows();
		Windows win1 = new Windows(10);
		
		new Windows().show(); //Anonymous Object
	}

}
