package FunctionsConcept;

public class Employee {

	// no return & no input
	public void test() {
		System.out.println("test method...");
	}
	
	public String getTrainerName() {
		System.out.println("prinitng trainer name " );
		String name = " Chinmay";
		return name;
	}
	
	public int getMarks() {
		int a = 10;
		int b = 20;
		int c = -5;
		int finalmarks = a+b+c;
		return finalmarks;
	}
	
	public boolean isElementExists() {
		System.out.println("checking element exits....");
		return false;
	}
	
	//
	public int sum(int x,int y) { // arguments
		int sum = x + y;
		System.out.println("adding two numbers....");
		return sum;
	}
	
	// main method is caller method
	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		e1.test();
		String n = e1.getTrainerName();
		System.out.println(n);	
	// System.out.println(e1.getTrainerName()); // not the right approach to call the function
		int m = e1.getMarks();
		System.out.println(m);
		
		boolean flag = e1.isElementExists();
		if(flag) {
			System.out.println("click on the element.....");
		}
		else {
			System.out.println("element doesnot exists....");
		}
		
		
		int s1 = e1.sum(10, 30); // arguments / values , call by value
		System.out.println(s1);
	}

}
