package Part33_IntPredicate;

import java.util.function.IntPredicate;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IntPredicate predicate = (input1)-> input1>18;
		System.out.println(predicate.test(12));
	}
}
