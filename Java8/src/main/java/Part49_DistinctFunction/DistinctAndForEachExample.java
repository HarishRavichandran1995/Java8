package Part49_DistinctFunction;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctAndForEachExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> names = Arrays.asList("harish","karthi","hema","harish","thatha","Harish");
		names=names.stream().distinct().collect(Collectors.toList());
		System.out.println(names);
		
		List<String> names1 = Arrays.asList("harish","karthi","hema","harish","thatha","Harish");
		names1.stream().distinct().forEach(System.out::println);
		
		
		

	}

}
