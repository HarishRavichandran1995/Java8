package Part58_NoneMatch;

import java.util.Arrays;
import java.util.List;

public class NoneMatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			List<String> ab = Arrays.asList("Silent","Silent","Silent","Silent");
			boolean anyMatch = ab.stream().noneMatch(word->word.equalsIgnoreCase("Shout"));
			System.out.println(anyMatch);

		}

	}
