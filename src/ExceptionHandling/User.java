package ExceptionHandling;

public class User {

	public static void main(String[] args) {

// 1st scenario : finally is block used after try catch block 
		
//		System.out.println("a");
//		System.out.println("a");
//		System.out.println("a");
//
//		try {
//
//			int i = 9/3; 
//			System.out.println("Hello world...");
//		}
//		catch(Exception e) {
//			System.out.println("AE is coming.....");
//			e.printStackTrace();
//		}
//
//		finally {
//			System.out.println("Iam in finally block...");
//		}

		
		
// 2nd scenario : there can be instances, where we can write finally after try block without using catch block
		try {

			int p = 10/2; 
		}
		finally {
			System.out.println("printing finally block without catch...");
		}


	}

}
