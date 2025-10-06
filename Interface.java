package Learning;

class Character{
	public void character(Parent p) {
		p.behavor();
	}
}

interface GrandParent{
	int age=100;	// Final and Static
	void hope();
}
/*
interface GParent extends GrandParent{
	
}
*/
interface Parent{
	int age=50;	// Final and Static
	void behavor();
}

class Mother implements Parent,GrandParent{

	public void behavor() {
		// TODO Auto-generated method stub
		System.out.println("Mother");
	}
	public void hope() {
		System.out.println("Grand Mother");
	}
}

class Father implements Parent, GrandParent{

	public void behavor() {
		// TODO Auto-generated method stub
		System.out.println("Father");
	}
	public void hope() {
		System.out.println("Grand Father");
	}
	
}

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent m = new Mother();
		Parent f = new Father();
		
		GrandParent gm = new Mother();
		GrandParent gf = new Father();
		
		System.out.println(GrandParent.age);
		System.out.println(Parent.age);
		gf.hope();
		gm.hope();
		f.behavor();
		m.behavor();
		
		Character c = new Character();
		c.character(f); // Father
		c.character(m); // Mother
	}

}
