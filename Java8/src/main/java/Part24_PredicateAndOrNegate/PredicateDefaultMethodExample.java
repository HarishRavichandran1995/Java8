package Part24_PredicateAndOrNegate;

import java.util.function.Predicate;

public class PredicateDefaultMethodExample {

	Predicate<String> interviewInput;
	Predicate<String> degreeInput;
	Predicate<Boolean> oppsoite;
	

	public void andExample() {
		
		interviewInput = iInput->iInput.equalsIgnoreCase("Yes");
		degreeInput = dInpput->dInpput.equalsIgnoreCase("Yes");
		System.out.println("And Example "+interviewInput.and(degreeInput).test("Yes"));
		
		

	}

	public void orExample() {
		
		interviewInput = iInput->iInput.equalsIgnoreCase("Yes");
		degreeInput = dInpput->dInpput.equalsIgnoreCase("No");
		System.out.println("OR example "+interviewInput.or(degreeInput).test("Yes"));

	}

	public void negateExample() {
		oppsoite = input->input;
		System.out.println("Negate Example "+oppsoite.negate().test(false));
		

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PredicateDefaultMethodExample methodExample = new PredicateDefaultMethodExample();
		methodExample.andExample();
		methodExample.orExample();
		methodExample.negateExample();

	}

}
