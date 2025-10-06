package Learning;

//class A extends Thread
class A implements Runnable{
	public void run() {
		for ( int i=0 ; i<100 ;i++) {
			System.out.println("Hi");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}

//class B extends Thread
class B implements Runnable{
	public void run() {
		for ( int i=0 ; i<100 ;i++) {
			System.out.println("Hello");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
class Counter{
	int count;
	//public void increment()
	public synchronized void increment(){
		count++;
	}
}
public class MultipleThreads {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		A a = new A();
		B b = new B();
		
		//System.out.print(a.setPriority(Thread.MAX_PRIORITY));
		//System.out.print(b.setPriority(Thread.MIN_PRIORITY));
		
		a.start();
		try {
			Thread.sleep(5);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		b.start();
		
		
		//Thread t1 = new Thread(a);
		//Thread t2 = new Thread(b);
		//t1.start();
		//t2.start();
		
		
		Runnable r1 = () ->
		{
			for ( int i=0 ; i<100 ;i++) {
				System.out.println("Hi");
				try {
					Thread.sleep(10);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
		Runnable r2 = () ->
		{
			for ( int i=0 ; i<100 ;i++) {
				System.out.println("Hello");
				try {
					Thread.sleep(10);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		t1.start();
		t2.start();
		*/
		Counter c = new Counter();
		
		Runnable r1 = () ->
		{
			for ( int i=0 ; i<100 ;i++) {
				c.increment();
			}
		};
		Runnable r2 = () ->
		{
			for ( int i=0 ; i<100 ;i++) {
				c.increment();
			}
		};
		
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		t1.start();
		t2.start();
		
		try {
			t1.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(c.count);
	}

}
