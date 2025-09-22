package Learning;

class Mobile{
	String brand;
	int price;
	static String typeName;
	
	public Mobile(){
		brand = "iOS";
		price = 60000;
		System.out.println("Constructor");
	}
	
	static {
		typeName = "Phone";
		System.out.println("Static Block");
	}
	public void show() {
		System.out.println("Brand: "+brand+" Type: "+typeName+" Price: "+price);
	}
	
	public static void showStatic(Mobile mbl) {
		System.out.println("Brand: "+mbl.brand+" Type: "+typeName+" Price: "+mbl.price);
	}
}
public class StaticKeyword {

	public static void main(String[] args) throws ClassNotFoundException {
		// TODO Auto-generated method stub
		Class.forName("Learning.Mobile");
		
		Mobile mbl1= new Mobile();
		mbl1.brand="Samsung";
		mbl1.price=20000;
		//mbl1.typeName="Android";
		
		Mobile mbl2= new Mobile();
		mbl2.brand="iPhone";
		mbl2.price=60000;
		//mbl2.typeName="iOS";
		
		//Mobile.typeName="SmartPhone";
		
		mbl1.show();
		mbl2.show();
		
		Mobile.showStatic(mbl1);
		Mobile.showStatic(mbl2);
	}
}
