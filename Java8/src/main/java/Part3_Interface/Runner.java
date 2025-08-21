package Part3_Interface;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		IParent iParent = new IParent() {
			
			@Override
			public void methodChange() {
				// TODO Auto-generated method stub
				System.out.println("Using anonymous class");
			}
		};
		iParent.methodChange();

		Child child = new Child();
		child.methodChange();
	}

}
