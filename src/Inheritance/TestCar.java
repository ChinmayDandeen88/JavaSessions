package Inheritance;

public class TestCar {

	public static void main(String[] args) {
		
		BMW b = new BMW();
		b.start(); // method over riding is happening here, overrided method is been cald of BMW's 
		b.refuel();// from inherited 
		b.stop(); // from inherited 
		b.AutoParking(); // from individual from bmw class
		b.Engine();
		b.myloading();
		b.restart();
		// b.billing();
		BMW.billing(); // parents class static method can be called using child class name  
		Car.billing(); // but if child has same static method,then child class static method is called 
		
		
		// static methods can be overloaded but cannot be overridden < important > 
		
		
		System.out.println("------------******--------------");
		
		Car c = new Car();
		c.start();
		c.refuel();
		c.stop();
		c.Engine();
		
		System.out.println("----------------$$$$$$$$----------------");
		
		Audi au = new Audi();
		au.start();
		au.refuel();
		au.stop();
		au.theftSafety();
		au.Engine();
		
		System.out.println("------------------------------------------------");
		// top casting
		// child class object can be referred by parent class reference variable
		// IS a relationship
		
		Car c1 = new BMW();
		c1.start();
		c1.refuel();
		c1.stop();
		// cannot access individual methods of child class cannot be accessed 
		System.out.println(c1.speed); //variables of child class cannot be over ridden-not applicable on varibales

		System.out.println("------------------------------------------------");
		// down casting
		//BMW b1 = (BMW) new Car(); // ClassCastException occurs - it cannot be done < runtime exception >
	}

}
