package Learning;

class Details{
	private String name;
	private int id;
	
	public void SetName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void SetID(int id) {
		this.id = id;
	}
	
	public int getID() {
		return id;
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Details deta = new Details();
		deta.SetName("Angel");
		deta.SetID(30929);
		
		System.out.println("Employee Name: "+ deta.getName() +" Employee ID: "+ deta.getID());
	}
}
