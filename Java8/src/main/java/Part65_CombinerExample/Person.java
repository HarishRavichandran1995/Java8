package Part65_CombinerExample;

import java.util.Optional;

public class Person {
	 private String name;
	 private int age;
	    private Optional<Car> car;

	    public Person(String name,int age, Car car) {
	        super();
	        this.name = name;
	        this.car = Optional.ofNullable(car);
	        this.age = age;
	    }

	    public String getName() {
	        return name;
	    }

	    public Optional<Car> getCar() {
	        return car;
	    }
	    public Integer getAge() {
	        return age;
	    }

	    public String getCarInsuranceName(Person person) {
	    	
	    	Optional<Person> optPerson = Optional.of(person); 
	    	
	    	return optPerson
	    			.flatMap(Person::getCar)
	    			.flatMap(Car::getInsurance)
	    			.map(Insurance::getName)
	    			.orElse("one of the value is NULL");
	        
	    }
	

}
