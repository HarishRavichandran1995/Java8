package Part31_BiPredicate;

import java.util.function.BiPredicate;

public class BiPredicateExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Last name should not be empty
		BiPredicate<String, String> example1 = (n1,n2)->{
			return n2.length()>0;
		};
		
		System.out.println(example1.test("Harish", "Ravichandran"));
		
		// String is equal to String 2
		
		BiPredicate<String, String> example2 = (n3,n4)->{
			return n3.equals(n4);
		};
		System.out.println(example2.test("AGNI", "agni"));
		

		BiPredicate<String, String> example3 = (n3,n4)->{
			return n3.equalsIgnoreCase(n4);
		};
		System.out.println(example3.test("AGNI", "agni"));
		
		
		
		
		

	}

}
