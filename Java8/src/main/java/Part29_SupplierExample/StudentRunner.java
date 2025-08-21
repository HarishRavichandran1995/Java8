package Part29_SupplierExample;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class StudentRunner {
	public static void main(String[] args) {
		
		Student student1 = new Student("Riya", 47.2);
		Student student2 = new Student("Arya", 67.5);
		Student student3 = new Student("John", 89.2);
		List<Student> list = new ArrayList<Student>();
		list.add(student1);
		list.add(student2);
		list.add(student3);
		Supplier<List<Student>> supplierExample = ()->{return list;};
		System.out.println(supplierExample.get());
	}
	
	
	
	

}
