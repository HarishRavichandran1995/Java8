package Part69_UnmodifiableListSet;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UnModifiableListSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> asList = Arrays.asList("Agni", "Sun", "Jira");
		List<Integer> collect = asList.stream().map(String::length).collect(Collectors.toList());
		// toUnmodifiableList gives UnsupportedOperationException
		
		collect.add(6);
		collect.forEach(System.out::println);

	}

}
