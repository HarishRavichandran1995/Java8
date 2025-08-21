package Part20_Function;

import java.util.function.Function;

public class Runner {

	public void usingLmabdaStyle() {
		Function<Integer, Double> usdInr =(usd)->usd*81.5;
		usdInr.apply(10);
		
	}
	
	public void usingAnonymousInnerClass() {
		Function<Integer, Double> functionExample = new Function<Integer, Double>() {
			
			@Override
			public Double apply(Integer usd) {
				// TODO Auto-generated method stub
				return usd*81.5;
			}
		};
		System.out.println(functionExample.apply(10));;
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		UsdToInr inr = new UsdToInr();
		System.out.println(inr.usdToInr(10));
		
		Runner runner = new Runner();
		runner.usingLmabdaStyle();
		runner.usingAnonymousInnerClass();

	}

}
