package ExceptionHandling;


// Interview Question important 


public class Customer {


	public static int getMarks(String name) {

		System.out.println("customer name is "+name);

		if(name.equals("praveen")) {

			try {
				int i = 9/0;
				return 60;
			}
			catch(Exception ae) {
				System.out.println(" AE is coming...");
				return 70;
			}
			finally {
				System.out.println("finally block is getting executed...");
				// System.exit(0); // shut down the JVM
				return 32;
			}
			

			//return 100;
		}
		if(name.equals("chinmay")) {
			return 95;
		}
		if(name.equals("modi")) {
			return 100;
		}
		else {
			System.out.println("customer is not found...");
		}
		return -1;

	}

	public static void main(String[] args) {

		 int m1 = getMarks("praveen");
		 System.out.println(m1);


	}

}
