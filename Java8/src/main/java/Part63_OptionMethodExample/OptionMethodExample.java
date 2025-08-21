package Part63_OptionMethodExample;

import java.util.Optional;

public class OptionMethodExample {
	
	public static void isPresentExample() {
		Optional<String> isPresentExample = Optional.of("Agni");
		boolean present = isPresentExample.isPresent();
		System.out.println("isPresentExample " + present);
	}
	
	public static void isEmptyExample() {
		Optional<String> isEmptyExample = Optional.of("Agni");
		boolean present = isEmptyExample.isPresent();
		System.out.println("isEmptyExample " + present);
		
	}
	
	public static void ifPresentExample() {
		Optional<String> ifPresentExample = Optional.ofNullable("Agni");
		ifPresentExample.ifPresent(str->System.out.println(str));
	}
	
	public static void orElseExample() {
		Object orElseExample = Optional.ofNullable(null).orElse("Agni");
		System.out.println(orElseExample);
		
	}
	
	public static void getExample() {
		Optional<String> getExample = Optional.of("Second");
		System.out.println(getExample.get());
	}
	
	public static void orElseGetExample() {
		Object orElseGetExample = Optional.ofNullable("First").orElse("Agni");
		System.out.println(orElseGetExample);
		
	}
	
	public static void orElseThrowExample() {
		Optional<String> orElseThrowExample = Optional.ofNullable(null);
		System.out.println(orElseThrowExample.orElseThrow(()-> new IllegalArgumentException()));;
	}
	
	public static void main(String[] args) {
		
		isPresentExample();
		isEmptyExample();
		ifPresentExample();
		orElseExample();
		getExample();
		orElseGetExample();
		orElseThrowExample();
		
	}

}
