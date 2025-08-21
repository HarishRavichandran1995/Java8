package Part44_ProblemStatementWithAndWithoutStreams;

public class Dish {
	
	private String dishName;
	private boolean isVegetarian;
	private DishType type;
	private int price;
	
	public enum DishType{
		STARTER, MAIN_COURSE, CURRY, DESSERTS, OTHERS
	}
	
	public Dish(String dishName, boolean isVegetarian, DishType type, int price) {
		this.dishName=dishName;
		this.isVegetarian=isVegetarian;
		this.type=type;
		this.price=price;
	}

	public String getDishName() {
		return dishName;
	}

	public boolean isVegetarian() {
		return isVegetarian;
	}

	public DishType getType() {
		return type;
	}

	public int getPrice() {
		return price;
	}

}
