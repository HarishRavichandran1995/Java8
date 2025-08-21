package Part62_HandlingNullPointerException;

public class Runner {
	
	public static void main(String[] args) {
		Person adam = new Person("Adam", new Car("civic", new Insurance("United")));
		System.out.println(adam.getCarInsuranceName(adam));
		
		
	}

}
