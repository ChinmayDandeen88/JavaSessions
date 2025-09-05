package MyPackage;

public class BMW extends Car{

	public void startCar() {
		System.out.println("start BMW method().........");
	}
	
	@Override				// if in parents class same method has protected & public 
	public void stopCar() { // I can write protected also & also i can write public - but not private & default 
		System.out.println("stop BMW method().........");
	}
}
