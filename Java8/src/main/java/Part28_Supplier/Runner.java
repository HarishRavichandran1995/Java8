package Part28_Supplier;

import java.util.Calendar;
import java.util.function.Supplier;

public class Runner implements Supplier<Object> {

	@Override
	public Object get() {
		// TODO Auto-generated method stub
		Calendar calendar = Calendar.getInstance();
		return calendar.getTime();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runner runner = new Runner();
		System.out.println(runner.get());

		Supplier<Object> supplier = new Supplier<Object>() {

			@Override
			public Object get() {
				// TODO Auto-generated method stub
				Calendar calendar = Calendar.getInstance();
				return calendar.getTime();
			}
		};
		System.out.println(supplier.get());
		
		Supplier<Object> supplierExample=	()->{
			Calendar calendar = Calendar.getInstance();
			return calendar.getTime();
		};
		System.out.println(supplierExample.get());



	}



}
