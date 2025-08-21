package Part53_MapFunction;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountCharExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> ab = Arrays.asList("Harish", "Jacob de dj", "AB DE Villiers", "Shawn Michelas");
		List<Integer> collect = ab.stream().map(word->word.length()).collect(Collectors.toList());
		collect.forEach(System.out::println);
	}

}
