package Part13_DefaultMethodsHandsOn;

public class Edge implements Browse {

	
	@Override
	public void browse() {
		// TODO Auto-generated method stub
		System.out.println("edge browser");
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Edge edge = new Edge();
		edge.browse();
		edge.playMedia();

	}


}
