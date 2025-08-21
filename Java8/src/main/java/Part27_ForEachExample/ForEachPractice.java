package Part27_ForEachExample;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ForEachPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(1,2,5,6,7);
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println("+++++++++++++++++++++");
		
		for (Integer integer : list) {
			System.out.println(integer);	
		}
		
		System.out.println("+++++++++++++++++++++");
		
		Consumer<Integer> phrase = input->System.out.println(input);
		list.forEach(phrase);
		System.out.println("+++++++++++++++++++++");
		

	}

}
