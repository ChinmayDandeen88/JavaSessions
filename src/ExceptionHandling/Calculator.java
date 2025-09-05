package ExceptionHandling;


// runtime exception - unchecked exceptions 
// basic funda for catch block is reporting 
public class Calculator {

	public static void main(String[] args) {
		
		div(10,0);
		System.out.println("Bye...");

	}

	private static void div(int a, int b) {
		
		try {
		int c = a/b;
		System.out.println(c);
		}
		catch(ArithmeticException e) {
			System.out.println("B happens to be zero, hence AE exception....");
			e.printStackTrace();
		}
	}

}
