package Part15_staticMethodExample;

public class Benz implements Car {
	
	// static methods cannot be overrided
	public static void start() {
		System.out.println("Started from static method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Benz benz = new Benz();
		//benz.start();
		Car.start();
	}

}
