package Learning;

class ConditionalStatement{
	
	public void ifStatement(int age) {
		if ( age > 18 ) {
			System.out.println("Eligible to vote");
		}
	}
	
	public void ifElseStatement(int age) {
		if ( age > 18 ) {
			System.out.println("Eligible to vote");
		}
		else {
			System.out.println("not eligible to vote ");
		}
	}
	
	public void ifElseIfStatement(int age) {
		if ( age < 18 ) {
			System.out.println("Child");
		}
		else if ( age > 18 ) {
			System.out.println("Adult");
		}
		else if ( age > 60 ) {
			System.out.println("senior");
		}
		else {
			System.out.println("Not Matched");
		}
	}
}

class LoopingStatement{
	
	public void forLoop(int n) {
		for ( int i=0; i<n; i++) {
			System.out.print(i);
		}
	}
	
	public void whileLoop(int n) {
		int i=0;
		while ( i<n ) {
			System.out.print(i);
			i++;
		}
	}
	
	public void doLoop(int n) {
		int i=0;
		do{
			System.out.print(i);
			i++;
		}while ( i<n );
	}
}

public class ControlFlow {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConditionalStatement cs = new ConditionalStatement();
		LoopingStatement ls = new LoopingStatement();
		
		cs.ifStatement(25);
		cs.ifElseStatement(4);
		cs.ifElseIfStatement(25);
		
		ls.forLoop(2);
		ls.whileLoop(3);
		ls.doLoop(4);
	}
}
