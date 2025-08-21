package Part30_BiFunction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;

public class BiFunctionExample {
	
	public static void main(String[] args) {
		
		BiFunction<String, String, String> nameCombine = (n1,n2)->n1+" "+n2;
		System.out.println(nameCombine.apply("Harish", "Ravichandran"));
		
		BiFunction<Integer, Integer, Number> nameAdd = (n3,n4)-> (n3+n4)/2.0;
		System.out.println(nameAdd.apply(1, 2));
		
		List<String> list1 = Arrays.asList("Bat","Wonder","Super");
		List<String> list2 = Arrays.asList("Man","Woman","Man");
		List<String> list3 = new ArrayList<String>();
		
		BiFunction<List<String>, List<String>, List<String>> nameing = (n1,n2)->{
		for (int index = 0; index < n1.size(); index++) {
			System.out.println(n1.get(index)+" "+ n2.get(index));
		}
		return list3;
	};
	nameing.apply(list1, list2);
		}
}
