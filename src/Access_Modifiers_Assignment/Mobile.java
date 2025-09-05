package Access_Modifiers_Assignment;





public class Mobile {

	String name;
	int price;
	String model;
	String color;
	
	
	public String Mobile_name() {
		return name;
	}
	
	private int Mobile_price() {
		return price;	
	}
	
	protected String Mobile_model() {
		return model;
	}
	
	void Mobile_color() {
		return;
	}
	
	
	public static void main(String[] args) {
		
		Mobile m = new Mobile();
			
		m.Mobile_color();
		m.Mobile_name();
		m.Mobile_model();
		m.Mobile_price();
	}

}
