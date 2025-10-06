package Learning;

abstract class Car{
	public abstract void drive();
	
	public void playMusic() {
		System.out.println("Play Music");
	}
}

class Honda extends Car{
	public void drive() {
		System.out.println("Drive");
	}
	
}

public class AbstractKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car obj = new Honda();
		obj.drive();
		obj.playMusic();
		
		Car obj1 = new Car() {
			public void drive() {
				System.out.println("Drive(Anonymous)");
			}
		};	//Anonymous Inner Class
		obj1.drive();
		obj1.playMusic();
	}

}
