package Part26_ConsumerExample;

import java.util.function.Consumer;

public class ConsumerPractice {
	
	public void usingAnonymous() {
		
		Consumer<String> consumer = new Consumer<String>() {
			
			@Override
			public void accept(String word) {
				// TODO Auto-generated method stub
				System.out.println(word + " is a word");
			}
		};
		consumer.accept("Mapillai");
	}
	
	public void usinglambda() {
		Consumer<String> phrase1 = input->System.out.println(input+" is a word");
		phrase1.accept("Mapillai");
		Consumer<String> phrase2 = input->System.out.println(input+" is a emotion");
		phrase1.accept("Vanakkam da Mapillai");
		phrase1.andThen(phrase2).accept("Vanakam di mapla");
		
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConsumerPractice consumerPractice = new ConsumerPractice();
		consumerPractice.usingAnonymous();
		consumerPractice.usinglambda();

	}

}
