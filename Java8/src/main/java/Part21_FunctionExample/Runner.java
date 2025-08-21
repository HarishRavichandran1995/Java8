package Part21_FunctionExample;

import java.util.function.Function;

public class Runner {
	
	public void askRockyLambdaStyle() {
		
	Function<String, String> rockyAnswer=(question)-> {return "intha Ulagam!!!";};
	System.out.println(rockyAnswer.apply("Yennatha dhan venum unnaku"));		
	}
	
	public static void findSquare() {
		Function<Integer, Integer> square =  input->input*input;
		System.out.println(square.apply(10));
	}
	
	public static void countLetter() {
		Function<String, Integer> countLetter = word->word.length();
		System.out.println(countLetter.apply("Leo"));
	}

	public static void convertUpperCase() {
		Function<String, String> newSentence =sentence->sentence.toUpperCase();
		System.out.println(newSentence.apply("is a cat?"));
		
	}
	
	public static void isEmptyExample() {
		Function<String, Boolean> word = inputString->inputString.isEmpty()||inputString.equals("");
		System.out.println(word.apply(""));
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		RockyBhai bhai = new RockyBhai();
		System.out.println(bhai.question("Yennatha dhan venum unnaku"));
		Runner runner = new Runner();
		runner.askRockyLambdaStyle();
		findSquare();
		countLetter();
		convertUpperCase();
		isEmptyExample(); 
		

	}

}
