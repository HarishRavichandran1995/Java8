package Part2_AbstractClass;


public class Runner {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent child1 = new Parent() {
			
			public void findPartner() {
				System.out.println("unanimous inner class my life my rules");
			}
		};
		child1.findPartner();
		child1.asset();

	}

}
