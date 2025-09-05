package Inheritance;

    public class BMW extends Car {

	// method overriding - dynamic polymosrphism is taking place here 
	// when we have method in parent class & same method is child class 
	// 1. with same name
	// 2. with same number of parameters with same sequence & same return type
	// 3. user @override annotations for best practices 

	int speed = 200;

	@Override
	public void start() { // here method overriding is happening 
		System.out.println("push-start button feature from bmw ");	
	}

	@Override
	public void Engine() {
		System.out.println("vehicle class - engine -- modified by BMW");
	}

	public void AutoParking() {
		System.out.println("BMW's own auto parking feature...");
	}

	// Has-a relationship : compostion 
	public void myloading() {
		Truck tr = new Truck();
		tr.loading();
		System.out.println("BMW loading method taking place here....");
	}

	//	public final void restart() {
	//		System.out.println("car class restart().......");
	//	}
	// FINAL method cannot be overridden but can be inherited

	
	public static void billing() { // this static individual method of bmw - parent static,child static, know as method hiding
		System.out.println("BMW billing method().....");
	}
	
//	@Override                                            
//	private void locking() {
//		System.out.println("BMW locking method()....");
//	}


}
