package ExceptionHandling;


// throws method is just used to throw exception thats all, but it will not handle exceptions
public class Testing {


	public void m1()  {
		System.out.println("M1 method()........");
			m2();
	}

	public void m2() {
		System.out.println("M2 method()........");
		try {
			m3();
		}
		catch(ArithmeticException e) {
			System.out.println("ArithmeticException is caught in M1()");
		}
	}

	public void m3() throws ArithmeticException {
		System.out.println("M3 method()........");
		int i = 10/0;
	}

	public static void main(String[] args) {

		Testing t = new Testing();
		//try {
		t.m1();
		//}
		//		catch(ArithmeticException e) { // not the right approach to write try catch in main method
		//			System.out.println("ArithmeticException is caught");
		//		}
		System.out.println("Bye.....");

	}

}
