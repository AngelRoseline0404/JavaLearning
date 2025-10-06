package Learning;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> num = Arrays.asList(3, 0 , 9 , 2, 9);
		
		Consumer<Integer> con = new Consumer<Integer>() {
			public void accept(Integer n) {
				System.out.println(n);
			}
		};
		
		Consumer<Integer> cons = (n) -> System.out.println(n);
		
		num.forEach(con);
		num.forEach(cons);
		num.forEach(n -> System.out.println(n));
		
		Stream<Integer> s1= num.stream();
		Stream<Integer> s2= s1.filter(n -> (n%2==0));
		Stream<Integer> s3= s2.map(n -> (n+2));
		int result = s3.reduce(0, (c,e) -> (c+e));
		
		int result1 = num.stream()
						.filter(n -> (n%2==0))
						.map(n -> (n+2))
						.reduce(0, (c,e) -> (c+e));
		
		System.out.println(result);
		System.out.println(result1);
	}

}
