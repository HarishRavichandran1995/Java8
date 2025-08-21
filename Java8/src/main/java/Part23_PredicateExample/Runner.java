package Part23_PredicateExample;

import java.util.function.Predicate;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EligibilityCheck check = new EligibilityCheck();
		System.out.println(check.eligibility(20));
		
		Predicate<Integer> elgi = age->age>=18;
		System.out.println(elgi.test(20));

	}

}
