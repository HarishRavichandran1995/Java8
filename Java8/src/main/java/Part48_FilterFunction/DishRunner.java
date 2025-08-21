package Part48_FilterFunction;

import java.awt.Window.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.omg.IOP.CodecPackage.TypeMismatchHelper;

import Part48_FilterFunction.Dish.DishType;



public class DishRunner {
	
	static List<Dish> dishList = null;
	
	public static void getVegetarian() {
		List<Dish> vegDish = dishList.stream().filter(Dish::isVegetarian)
		.collect(Collectors.toList());
		
		vegDish.forEach(items->System.out.println(items.getDishName()));
		
	}
	
	
	
	public static void main(String[] args) {
		
		Dish dish1 = new Dish("Chicken Biryani", false, DishType.MAIN_COURSE, 120);
		Dish dish2 = new Dish("Spring Rolls", true, DishType.STARTER, 100);
		Dish dish3 = new Dish("Paneer Butter Masala", true, DishType.CURRY, 200);
		Dish dish4 = new Dish("Lamb Rogan Josh", false, DishType.CURRY, 250);
		Dish dish5 = new Dish("Chocolate Brownie", true, DishType.DESSERTS, 350);
		Dish dish6 = new Dish("Vegetable Soup", true, DishType.STARTER, 80);
		Dish dish7 = new Dish("Grilled Chicken", false, DishType.MAIN_COURSE, 220);
		Dish dish8 = new Dish("Mango Ice Cream", true, DishType.DESSERTS, 180);
		Dish dish9 = new Dish("Fried Rice", true, DishType.OTHERS, 300);
		Dish dish10 = new Dish("Shrimp Tempura", false, DishType.STARTER, 150);
		   dishList =   Arrays.asList(dish1,dish2, dish3, dish4, dish5, dish6, dish7, dish8, dish9, dish10);
		   getVegetarian();
		
	}
}
