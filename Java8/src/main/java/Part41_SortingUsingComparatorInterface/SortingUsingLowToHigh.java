package Part41_SortingUsingComparatorInterface;

import java.util.Comparator;

public class SortingUsingLowToHigh implements Comparator<Mobile>{

	@Override
	public int compare(Mobile o1, Mobile o2) {
		// TODO Auto-generated method stub
		return o1.getPrice()-o2.getPrice();
	}

	
}
