package ExceptionHandling;

public class Employee {

	String name;

	public static void main(String[] args) {

		System.out.println("A");
		System.out.println("A");
		System.out.println("A");

		try {
			int i = 9/0;

			int num[] = new int[2]; // ArrayIndexOutOfBoundsException
			num[4] = 100;

			Employee obj = new Employee();
			obj = null; // Null pointer exception
			obj.name = "Chinmay";
			System.out.println("Hello world");
		}

		//		catch ( Error e) {				// catch block is not executed because, exceptional is not error 
		//			System.out.println("error is coming...");
		//			e.printStackTrace();
		//		}


		catch(ArithmeticException ae) {
			System.out.println("Arithmetic Exception coming soon...");
			ae.printStackTrace();
		}

		catch(NullPointerException ae) {
			System.out.println("Null pointer exception coming soon...");
			ae.printStackTrace();
		}

		catch(Throwable e) { // can be Arithmetic --> exception --> Runtime --> Throwable anything can be written 
			// donot write Object
			System.out.println("some exception is coming....");
			e.printStackTrace();


			System.out.println("Bye");


		}
	}
}

