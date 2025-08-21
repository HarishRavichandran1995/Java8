package Part59_FindFirstFindAny;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstFindAny {
	
	public static void findFirst() {
		
		List<String> asList = Arrays.asList("One", "Two", "Three");
		Optional<String> first = asList.stream().findFirst();
		System.out.println(first.get());
	}
	
	public static void findAny() {
		List<String> asList = Arrays.asList("One", "Two", "Three");
		Optional<String> first = asList.parallelStream().findAny();
		System.out.println(first.get());
	}

	public static void main(String[] args) {
		
	findFirst();
	findAny();
		

	}

}
