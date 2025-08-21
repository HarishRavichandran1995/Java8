package Part26_ConsumerExample;

import java.util.function.Consumer;

public class Child implements Consumer<String> {

	
	
	@Override
	public void accept(String word) {
		// TODO Auto-generated method stub
		System.out.println(word + "is a word");
	}
	
	
	public static void main(String[] args) {
		
		Child child = new Child();
		child.accept("Mapillai ");
	}

}
