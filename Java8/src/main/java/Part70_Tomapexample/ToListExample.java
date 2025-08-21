package Part70_Tomapexample;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ToListExample {
	public static void main(String[] args) {
		List<String> asList = Arrays.asList("Agni", "Sun", "Jira", "Agni");
		Map<String, Integer> collect = asList.stream().collect(Collectors.
											toMap(name->name , String::length, (key1,ket2)->key1));
		// instead of name->name we can Function.identity()
		// If we dont use merge Function we get iilegalSateexception 
																	
		System.out.println(collect);
	}

}
