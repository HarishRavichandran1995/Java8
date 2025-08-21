package Part22_ComposeAndThenExample;

import java.util.function.Function;

public class ComposeAndThenExample {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Function<String, String>	tenth=  study->{
			System.out.println("Study 10th Standard");
			return " ";
		};
		
		Function<String, String>	eleventh=  study->{
			System.out.println("Study 11th Standard");
			return " ";
		};
		tenth.andThen(eleventh).apply("study");
		System.out.println("======================");
		
		tenth.compose(eleventh).apply("study");
		
		

	}

}
