package Part55_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class FlatMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> DC = Arrays.asList("Batman", "Superman", "Flash");
        List<String> Marvel = Arrays.asList("Captain America", "Iron Man", "Spider-Man");
        List<String> XMen = Arrays.asList("Wolverine", "Magneto", "Professor X");
        
        List<List<String>> asList = Arrays.asList(DC, Marvel, XMen);
        System.out.println(asList);
        List<String> collect = asList.stream().flatMap(word->word.stream()).collect(Collectors.toList());
        Consumer<String> ab = word->System.out.println(word);
        collect.forEach(ab);
	}
}
