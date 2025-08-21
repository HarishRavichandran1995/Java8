package Part18_LambdaExpressionHandsOn;

public class CalculateRunner {
	
	public void usingClassicalWay() {
		Calculate calculate = new CalculatorImpl();
		System.out.println(calculate.add(10, 5));
	}
	
	public void usingAnonymousClass() {
		Calculate calculate = new Calculate() {
			
			@Override
			public int add(int num1, int num2) {
				// TODO Auto-generated method stub
				return num1+ num2;
			}
		};
		System.out.println(calculate.add(3, 5));
	}
	
	public void usingLambdaWay() {
		Calculate calImpl =(num1,num2)-> {return num1 + num2;};
		System.out.println(calImpl.add(10, 10));
	}
	
	

	public static void main(String[] args) {
		
		CalculateRunner calculateRunner = new CalculateRunner();
		calculateRunner.usingClassicalWay();
		calculateRunner.usingAnonymousClass();
		calculateRunner.usingLambdaWay();
		
	}

}
