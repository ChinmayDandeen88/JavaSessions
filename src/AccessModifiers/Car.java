package AccessModifiers;

public class Car {

	public String name;
	private int price;
	protected String model;
	String licenseNumber;
	
	public static void main(String[] args) {
		
		Car c = new Car();
		c.name="BMW";
		c.price=100;
		c.model="A2";
		c.licenseNumber = "903dfs";

	}

}
