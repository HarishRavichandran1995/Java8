package Part25_PredicateHandsOn;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class StudentRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student a = new Student("Riya", 100);
		Student b = new Student("Agni", 15.25);
		Student c = new Student("Arul", 15.25);
		
		List<Student> studeList = new ArrayList<Student>();
		studeList.add(a);
		studeList.add(b);
		studeList.add(c);
		
		Predicate<Double> lessThan40 = input->input<40;
		
		for (Student student : studeList) {
			if(lessThan40.test(student.getPercentage()))
			System.out.println(student.getName()+"  "+ student.getPercentage());
			
		}
		

	}

}
