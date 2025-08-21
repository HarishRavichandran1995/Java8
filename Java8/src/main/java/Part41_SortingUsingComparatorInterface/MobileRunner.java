package Part41_SortingUsingComparatorInterface;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import Part41_SortingUsingComparatorInterface.Mobile.Brand;




public class MobileRunner {
	
	public static List<Mobile> mobileList=null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile mobile1 = new Mobile(Brand.Apple, "13 ProMax", 12, 4600, 12, 16.2, "Black");
		Mobile mobile2 = new Mobile(Brand.Apple, "14 ProMax", 16, 4800, 12, 16.2, "Gold");
		Mobile mobile3 = new Mobile(Brand.Samsung, "Galaxy S23 Ultra", 16, 5000, 12, 17.0, "Green");
		Mobile mobile4 = new Mobile(Brand.Samsung, "Galaxy Z Fold4", 12, 4400, 10, 18.1, "Gray");
		Mobile mobile5 = new Mobile(Brand.Google, "Pixel 7 Pro", 12, 5000, 10, 16.7, "White");
		Mobile mobile6 = new Mobile(Brand.Google, "Pixel 6a", 6, 4410, 8, 16.0, "Charcoal");
		Mobile mobile7 = new Mobile(Brand.Huawei, "P50 Pro", 8, 4360, 10, 16.7, "Silver");
		Mobile mobile8 = new Mobile(Brand.Huawei, "Mate 50 Pro", 12, 4700, 12, 16.7, "Orange");
		Mobile mobile9 = new Mobile(Brand.Xiaomi, "Mi 12 Pro", 12, 4600, 12, 16.6, "Blue");
		Mobile mobile10 = new Mobile(Brand.Xiaomi, "Redmi Note 12", 8, 5000, 10, 16.4, "Black");
		Mobile mobile11 = new Mobile(Brand.OPPO, "Find X5 Pro", 12, 5000, 12, 16.7, "White");
		Mobile mobile12 = new Mobile(Brand.OPPO, "Reno 8 Pro", 8, 4500, 10, 16.2, "Black");
		Mobile mobile13 = new Mobile(Brand.Vivo, "X80 Pro", 12, 4700, 12, 16.8, "Gray");
		Mobile mobile14 = new Mobile(Brand.Vivo, "V25 Pro", 8, 4830, 8, 16.5, "Blue");
		Mobile mobile15 = new Mobile(Brand.OnePlus, "10 Pro", 12, 5000, 12, 16.7, "Emerald Green");
		
		

		mobileList = Arrays.asList(mobile1,mobile2,mobile3,mobile4,mobile5,mobile6,
				mobile7,mobile8,mobile9,mobile10,mobile11,mobile12,mobile13,mobile14,mobile15);
		
		displayMobile();
		lowToHigh();
	}
	
	public static void displayMobile() {
		 System.out.printf("%-10s %-25s %-10s %-10s %-15s %-15s %-15s%n",
	                "Brand", "Model", "Memory", "Price", "MegaPixel", "Display Size", "Color");
	        System.out.println("------------------------------------------------------------------------------------------");

	        // Print the table rows
	        for (Mobile mobile : mobileList) {
	            System.out.printf("%-10s %-25s %-10d %-10d %-15s %-15.1f %-15s%n",
	                    mobile.brand, mobile.model, mobile.memory, mobile.price, mobile.megapixel, mobile.displaySize, mobile.color);
	        }
	}
	
	public static void lowToHigh() {
		
		Collections.sort(mobileList, new SortingUsingLowToHigh());
		System.out.printf("%-10s %-25s %-10s %-10s %-15s %-15s %-15s%n",
                "Brand", "Model", "Memory", "Price", "MegaPixel", "Display Size", "Color");
        System.out.println("------------------------------------------------------------------------------------------");

        // Print the table rows
        for (Mobile mobile : mobileList) {
            System.out.printf("%-10s %-25s %-10d %-10d %-15s %-15.1f %-15s%n",
                    mobile.brand, mobile.model, mobile.memory, mobile.price, mobile.megapixel, mobile.displaySize, mobile.color);
        }
		
		
	
		
	}


}
