package Part40_SortingUsingComparableInterface;

public class Mobile implements Comparable<Mobile> {
	
	public Brand brand;
	public String model;
	public int memory;
	public int price;
	public int megapixel;
	public double displaySize;
	public String color;
	
	public enum Brand{
		Apple, Samsung, Google, Huawei, Xiaomi, OPPO, Vivo, OnePlus
	}

	public Mobile(Brand brand, String model, int memory, int price, int megapixel, double displaySize, String color) {
		super();
		this.brand = brand;
		this.model = model;
		this.memory = memory;
		this.price = price;
		this.megapixel = megapixel;
		this.displaySize = displaySize;
		this.color = color;
	}

	public Brand getBrand() {
		return brand;
	}

	public String getModel() {
		return model;
	}

	public int getMemory() {
		return memory;
	}

	public int getPrice() {
		return price;
	}

	public int getMegapixel() {
		return megapixel;
	}

	public double getDisplaySize() {
		return displaySize;
	}

	public String getColor() {
		return color;
	}

	@Override
	public int compareTo(Mobile mobileTwo) {
		// TODO Auto-generated method stub
		if (this.getPrice()>mobileTwo.getPrice()) {
			return 1;
		}
		else if (this.getPrice()<mobileTwo.getPrice()) {
			return -1;		
		}
		else 
			return 0;
	}
	
	
	
	
	

}
