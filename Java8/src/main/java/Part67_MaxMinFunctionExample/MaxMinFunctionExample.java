package Part67_MaxMinFunctionExample;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxMinFunctionExample {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7);
		Optional<Integer> reduceMax = numbers.stream().reduce((num1,num2)->Math.max(num1, num2));
		System.out.println(reduceMax.get());
		
		Optional<Integer> reduceMin = numbers.stream().reduce((num1,num2)->Math.min(num1, num2));
		System.out.println(reduceMin.get());
	}

}
