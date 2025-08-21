package Part5_MethodArgumentClassicalExample;

public class MethodArgumentExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Thread thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				for(int i=0;i<5;i++)
				  System.out.println("Anonymous inner class");			}
		});
		thread.start();
		
	}

}
