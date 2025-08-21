package Part56_AnyMatch;

import java.util.Arrays;
import java.util.List;

public class AnyMatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> ab = Arrays.asList("Silent","Shout","Silent","Silent");
		boolean anyMatch = ab.stream().anyMatch(word->word.equalsIgnoreCase("shout"));
		System.out.println(anyMatch);

	}

}
