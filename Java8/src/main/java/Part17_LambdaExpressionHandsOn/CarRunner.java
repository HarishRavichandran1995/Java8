package Part17_LambdaExpressionHandsOn;

public class CarRunner {
	
	public void usingClassicalWay() {
		Car benz = new Benz();
		benz.start();
	}
	
	public void usingAnonymousClass() {
		Car benz = new Car() {
			
			@Override
			public void start() {
				System.out.println("In anonymous inner class");
				
			}
		};
		benz.start();
	}
	
	public void usingLambdaExpression() {
		Car benz =()->System.out.println("using lamba ");
		benz.start();
	}
	
	

	public static void main(String[] args) {
		
		CarRunner carRunner = new CarRunner();
		carRunner.usingClassicalWay();
		carRunner.usingAnonymousClass();
		carRunner.usingLambdaExpression();

	}

}
