package OOP_Encapsulation;

public class MyUtil {

	public static void main(String[] args) {
		
		// TestUtil t = new TestUtil(); // constructor is private so we cannot access static variables by object
		TestUtil.launchurl();                      // accessing the method or variables is by using their class name 
		System.out.println(TestUtil.DEFAULT_TIME);

		// Math,system class are the private constructors....
	}

}
