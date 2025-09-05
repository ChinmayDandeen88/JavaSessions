package AccessModifier2;

import AccessModifiers.Car;

public class Audi extends Car{

	
	
	public static void main(String[] args) {
		
		String model ;
		
		Audi a = new Audi();
		// a.licenseNumber = "tyys"; //licenseNumber is protected in different package hence cannot be accessed in different
		                             // package
		// a.price; price is private 
		 a.model = "Audi123"; 
		 a.name ="Audi_name";
		 
		 
		
		
	}

}
