package Part57_AllMatch;

import java.util.Arrays;
import java.util.List;

public class AllMatch {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> ab = Arrays.asList("Silent","Silent","Silent","Silent");
		boolean anyMatch = ab.stream().allMatch(word->word.equalsIgnoreCase("Silent"));
		System.out.println(anyMatch);

	}

}
