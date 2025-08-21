package Part64_ReduceExample;

import java.util.Arrays;
import java.util.List;

public class ReduceMethodExample {
	
	public static void usingforEachExample() {
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		int sum=0;
		for (Integer num : numbers) {
			sum=sum+num;
		}
		System.out.println("sum using forEach " + sum);
		
	}
	
	public static void usingReduceExample() {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		Integer reduce = numbers.stream().reduce(0,(sum,element)->sum+element);
		System.out.println("Sum Using reduce example "+  reduce);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		usingforEachExample();
		usingReduceExample(); 	

	}

}
