package Part35_MethodReferenceInstanceMethod;

@FunctionalInterface
interface Ivanakkam{
	public void vankkam(String name);
}

public class InstanceExamplw {
	
	public void greet(String str) {
		System.out.println("Vanakkam  " + str);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Ivanakkam ivanakkam = (name)-> System.out.println("Vanakkam  " + name);
		ivanakkam.vankkam("Harish");
		
		InstanceExamplw examplw = new InstanceExamplw();
		
		Ivanakkam ivanakkam2 = examplw::greet;
		ivanakkam2.vankkam("Ravichandran");

	}

}
