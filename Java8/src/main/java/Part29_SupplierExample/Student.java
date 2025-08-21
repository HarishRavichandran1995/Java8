package Part29_SupplierExample;

public class Student {
	
	private String name;
	private double percentage;
	
	public Student(String name, double percentage) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.percentage = percentage;

	}
	
	public String getName() {
		return name;
	}
	
	public double getPercentage() {
		return percentage;
	}
	
	public String toString() {
		return "Name is "+ name+ " Percentage is "+ percentage;
		
	}

}
