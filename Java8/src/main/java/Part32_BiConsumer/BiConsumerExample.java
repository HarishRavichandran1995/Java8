package Part32_BiConsumer;

import java.util.function.BiConsumer;

public class BiConsumerExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BiConsumer<Integer, Integer> example1 = (input1,input2)->System.out.println(input1+input2);
		example1.accept(5, 5);
		
		BiConsumer<Integer, Integer> example2 = (input1,input2)->System.out.println(input1*input2);
		example2.accept(5, 5);

	}

}
