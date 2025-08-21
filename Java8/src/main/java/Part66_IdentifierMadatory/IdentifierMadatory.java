package Part66_IdentifierMadatory;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class IdentifierMadatory {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1,2,3,4,5);
		Optional<Integer> reduce = numbers.stream().reduce((sum,element)->sum+element);
		System.out.println("Sum Using reduce example "+  reduce.get());
	}

}
