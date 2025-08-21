package Part7_LambdaExpression;

public class LambaExample {


	public void sayHi() {
		System.out.println("Hi Agni");
	}

	/*
	 * Step1: ()->{System.out.println("Hi Agni");} 
	 * Step2: ()->System.out.println("Hi Agni");
	 */


	public void show(int num1) {
		System.out.println(num1);
	}

	/*
	 * //1 (int num1)->{System.out.println(num1);} 
	 * //2 (int num1)->System.out.println(num1); 
	 * //3 (num1)->System.out.println(num1); num1->System.out.println(num1);
	 */

	public int findSquare(int num1){
		return num1*num1;
	}
	
	
	/*
	 * //1 (int num1)->{return num1*num1;} 
	 * //2 (int num1)->return num1*num1; ==>(int num1)->{return num1*num1;} 
	 * //3 (num1)->{return num1*num1;} 
	 * //4  num1->{return num1*num1;}
	 */



	public static void main(String[] args) {
		// TODO Auto-generated method stub



	}

}
