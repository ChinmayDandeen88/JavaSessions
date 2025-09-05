package ConstructorConcept;

public class Car {

	String name;
	int price;
	String licensenumber;
	String model;
	final static int wheels = 4;
	
	public Car(String name) {
		this.name = name;
	}
	
	public Car(String name, int price) {
		this.name = name;
		this.price = price;
	}

	public Car(String name, String licensenumber) {
		this.name = name;
		this.licensenumber = licensenumber;
	}
	
	public Car(String name, int price, String licensenumber, String model) {
		this.name = name;
		this.price = price;
		this.licensenumber = licensenumber;
		this.model = model;
	}

	public static void main(String[] args) {
		
		Car c1 = new Car("Bmw");
		Car c5 = new Car("Mahindra");
		Car c2 = new Car("Maruti", 200000);
		Car c3 = new Car("Fronx", "789923wer");
		Car c4 = new Car("Venue", 1000000, "qwerty123", "XC");
		
		System.out.println(c2.name + " " + c2.licensenumber + " " + c2.model + " "+ c2.price); // POST
		c2.licensenumber="78fsed"; // UPDATE or PATCH
		System.out.println(c2.name + " " + c2.licensenumber + " " + c2.model + " "+ c2.price + " " + Car.wheels); // RETRIVE 
	}

}
