package Learning;
class MethodOverLoading{
	
	public int add(int num1, int num2) {
		return num1+num2;
	}
	public int add(int num1, int num2, int num3) {
		return num1+num2+num3;
	}
}

class Overriding{
	
	public int add(int num1, int num2) {
		return num1+num2;
	}
}

class MethodOverriding extends Overriding{
	
	public int add(int num1, int num2) {
		return num1+num2+1;
	}
}
public class Method {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverLoading mol = new MethodOverLoading();
		int result1=mol.add(10, 20);
		int result2=mol.add(10, 20, 30);
		System.out.println(result1 + " " + result2);
		MethodOverriding mor = new MethodOverriding();
		int return1=mor.add(10, 20);
		System.out.println(return1);
		
	}

}
