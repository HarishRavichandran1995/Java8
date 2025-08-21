package Part14_DefaultMethodMutipleInheritance;

public class Neenaga implements IThagapa,Aalu {

	
	@Override
	public void joinCollege() {
		// TODO Auto-generated method stub
		System.out.println("Study in US");
		IThagapa.super.joinCollege();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Neenaga neenaga = new Neenaga();
		neenaga.joinCollege();
	}


}
