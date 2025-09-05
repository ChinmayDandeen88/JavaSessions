package ExceptionHandling;

public class Utility {

	public static void main(String[] args) {
		
		String data = null;
		
		if(data==null) {
			System.out.println("data is not present...");
			throw new RuntimeException("===data is null==="); // throw is creating own exception
		}
		System.out.println("bye...!!");

	}

}
