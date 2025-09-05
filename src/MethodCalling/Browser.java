package MethodCalling;

// static method calling 

public class Browser {

	public static void m1() {
		System.out.println("m1 method...");
		m2();
	}
	
	public static void m2() {
	    System.out.println("m2 method...");	
	    m3();
	}
	public static void m3() {
		System.out.println("m3 method...");
		//m1();// stack over flow exception appears as it goes on loop format
	}
	
	public static void main(String[] args) {
		
		System.out.println("main method....");
		// static methods are called directly by method name or by class name
		m1();

	}

}
