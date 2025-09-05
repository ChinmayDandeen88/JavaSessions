package Inheritance;

// FINAL class cannot be inherited & cannot be parent class 
public class Car extends vehicle{

	int speed = 100;
	public void start() {
		System.out.println("car ---- start ");
	}
	
	public void stop() {
		System.out.println("car ---- stop ");
	}
	public void refuel() {
		System.out.println("car ---- refuel ");
	}
	@Override
	public void Engine() {
		System.out.println("vehicle class - engine modified by Car class ");
	}
	
	public final void restart() {
		System.out.println("car class restart().......");
	}
	
	public static void billing() {
		System.out.println("Car billing method().....");
	}
	
	private void locking() { // private methods cannot be overridden 
		System.out.println("car locking method()....");
	}

}
