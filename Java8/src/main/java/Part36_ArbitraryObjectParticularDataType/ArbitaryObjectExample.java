package Part36_ArbitraryObjectParticularDataType;

import java.util.function.Function;

public class ArbitaryObjectExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Function<String, String> toLowerCase = (str)->str.toLowerCase();
		System.out.println("Using lambda Expression " + toLowerCase.apply("HARISH"));
		
		Function<String, String> toLowerCase1 = String::toLowerCase;
		System.out.println("Using arbitary object " + toLowerCase1.apply("HARISH"));
		
		Function<String, Integer> toLength = (str)->str.length();
		System.out.println("Using lambda Expression " + toLength.apply("HARISH"));
		
		Function<String, Integer> toLength1 = String::length;
		System.out.println("Using arbitary object " + toLength1.apply("HARISH"));
		
		
		
		
		
		

	}

}
