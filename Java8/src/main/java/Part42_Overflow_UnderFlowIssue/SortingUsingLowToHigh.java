package Part42_Overflow_UnderFlowIssue;

import java.util.Comparator;

public class SortingUsingLowToHigh implements Comparator<Mobile>{

	@Override
	public int compare(Mobile o1, Mobile o2) {
		// TODO Auto-generated method stub
		//return o1.getPrice()-o2.getPrice();
		return Integer.compare(o1.getPrice(), o2.getPrice());
				
	}

	
}
