package Part54_FlatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PackRunner {

	static List<Pack> packages;
	
	public static void usingMapFunction() {
		List<List<String>> collect = packages.stream().map(pack->pack.getItems()).collect(Collectors.toList());
		collect.forEach(System.out::println);
	}
	
	public static void usingFlatMap() {
		packages.stream().map(Pack::getItems).flatMap(List::stream).forEach(System.out::println);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Pack masalaItems1 = new Pack("MASALA ITEMS", Arrays.asList("Biriyani Masala", "Idly Podi"));
	     Pack masalaItems2 = new Pack("MASALA ITEMS", Arrays.asList("Bajji Mix", "Tandoori Masala"));

	        packages = Arrays.asList(masalaItems1, masalaItems2);

	        System.out.printf("| %-15s | %-15s |%n", "NAME", "ITEMS");
	        for (Pack pack : packages) {
	            System.out.printf("| %-15s | %-15s |%n", pack.getName(), pack.getItems());
	        }
	        System.out.println("-------------");
	        usingMapFunction();
	        usingFlatMap();
	    }

	}


