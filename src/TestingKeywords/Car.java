package TestingKeywords;

public class Car {

	int speed = 100;
	
	
	public Car() {
		this(2000,90);
		System.out.println("Parent class default constructor is called....");
		
	}
	
	public Car(int i) {
		System.out.println("Parent class parameterized constructor is called...."+ i);
	}
	
	public Car(int i,int j) {
		System.out.println("BMW child class parameterized constructor is called...." + (i+j));
	}
	
	
	public void start() {
		System.out.println("car class start().... ");
	}
	
	public void stop() {
		System.out.println("car class stop().... ");
	}
}
