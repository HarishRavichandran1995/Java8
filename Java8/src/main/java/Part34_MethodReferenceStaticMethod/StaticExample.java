package Part34_MethodReferenceStaticMethod;

@FunctionalInterface
interface IAdd {
	
	public void add(int num1, int num2);
}

public class StaticExample {
	
	public static void sum(int input1, int input2) {
		System.out.println(input1 + input2);
	}
	
	public void usingAnonymousClass() {
		IAdd sum = new IAdd() {
			
			@Override
			public void add(int num1, int num2) {
				// TODO Auto-generated method stub
				System.out.println(num1+num2);
			}
		};
		sum.add(2, 2);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IAdd sum1 = (num1,num2)->  System.out.println("Using Lambda " +(num1+num2));
		sum1.add(5, 4);
		
		IAdd sum2= StaticExample::sum;
		sum2.add(3, 4);
		
		StaticExample example = new StaticExample();
		example.usingAnonymousClass();
		
		

	}

}
