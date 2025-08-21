package Part19_LambdaExpressionHandsOn;

public class PanchayatRunner {
	
	public void usingClassicalWay() {
		
		PanchayatImpl impl = new PanchayatImpl();
		System.out.println(impl.interrogate("ponnu kaiya puidchu ezhutiya"));
	}
	
	public void usingAnonymousClass() {
		
		IPanchayat iPanchayat = new IPanchayat() {
			
			@Override
			public String interrogate(String question) {
				// TODO Auto-generated method stub
				return "Enna " + question;
			}
		};
		System.out.println(iPanchayat.interrogate("ponnu kaiya puidchu ezhutiya"));
	}
	
	public void usingLambda() {
		IPanchayat panchayat =(question)-> {return "Enna " + question;};
		System.out.println(panchayat.interrogate("ponnu kaiya puidchu ezhutiya"));
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PanchayatRunner panchayatRunner = new PanchayatRunner();
		panchayatRunner.usingClassicalWay();
		panchayatRunner.usingAnonymousClass();
		panchayatRunner.usingLambda();
	}

}
