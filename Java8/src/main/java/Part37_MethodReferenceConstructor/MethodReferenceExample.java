package Part37_MethodReferenceConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public class MethodReferenceExample {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("batman");
		list.add("superman");
		list.add("WonderWoman");
		
		Set<String> set = new HashSet<String>(list);
		
		System.out.println(set);
		
		Function<List<String>,Set<String>> example1 = (list1)-> new HashSet(list);
		System.out.println("Using Lambda expression "+example1.apply(list));
		
		Function<List<String>,Set<String>> example2 = HashSet::new;
		System.out.println("Using arbitory object"+example2.apply(list));
	}

}
