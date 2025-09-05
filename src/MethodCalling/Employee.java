package MethodCalling;

public class Employee {

	String name = "Chinmay";
	int age = 40;
	
	public void sendMail() {
		System.out.println("send mail method....");
	}
	
	public static void getMail(Employee e2) {
		System.out.println("get mail method...");
		// Employee.sendMail(); does not work 
		System.out.println(e2.name);
		System.out.println(e2.age);
		e2.sendMail();
		
		e2.name ="Vidya";
		e2.age = 39;
		System.out.println(e2.name+ " " + e2.age);
	}
	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		Employee.getMail(e1); // call by reference 
		e1.name="Shreya";
		e1.age=36;
		System.out.println(e1.name +" " + e1.age);
		
		
		

	}

}
