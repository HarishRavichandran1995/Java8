package Part68_ToListExample;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ToListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		// List
		List<String> asList = Arrays.asList("Agni", "Sun", "Jira");
		List<Integer> collect = asList.stream().map(String::length).collect(Collectors.toList());
		System.out.println("Converting to List ");
		collect.forEach(System.out::println);
		
		// As Set
		List<String> asList1 = Arrays.asList("Agni", "Sun", "Jira","Agni");
		Set<String> collect2 = asList1.stream().collect(Collectors.toSet());
		System.out.println("Converting to set ");
		collect2.forEach(System.out::println);
		
		// To new Collection type
		List<String> asList2 = Arrays.asList("Agni", "Sun", "Jiraa","Agni");
		LinkedList<String> collect3 = asList2.stream().filter(str->str.length()>4).collect(Collectors.toCollection(LinkedList::new));
		collect3.forEach(System.out::println);


	}

}
