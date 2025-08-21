package Part65_CombinerExample;

import java.util.Arrays;
import java.util.List;

public class Runner {
	public static void main(String[] args) {
	
		Person adam = new Person("Adam",15, new Car("civic", new Insurance("LBS")));
		System.out.println(adam.getCarInsuranceName(adam));
		
		Person adam1 = new Person("Adam",15, new Car("civic",new Insurance("RHS")));
		System.out.println(adam1.getCarInsuranceName(adam1));
		
		List<Person> asList = Arrays.asList(adam, adam1);
		
		Integer reduce = asList.stream().reduce(0,(age1,age2)->age1+age2.getAge(), Integer::sum);
		System.out.println(reduce);
		
	}

}
