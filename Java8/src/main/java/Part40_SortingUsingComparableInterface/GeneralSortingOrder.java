package Part40_SortingUsingComparableInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneralSortingOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> list = new ArrayList<String>();
		list.add("Flash");
		list.add("WonderWoman");
		list.add("Batman");
		list.add("Superman");
		
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		
		}
	}


