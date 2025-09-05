package MethodCalling;

public class Customer {

	String name;
	int age;
	
	public void sendMail() {
		System.out.println("send mail method....");
		System.out.println(name);
		System.out.println(age);
	}
	
	public static void getMail() {
		System.out.println("get mail method....");
		Customer c = new Customer();
		c.sendMail();
		c.name="Chinmay_Dandeen";
		c.age=50;
		System.out.println(c.name);
		System.out.println(c.age);
	}
	
	
	public static void main(String[] args) {
		
		Customer.getMail();

	}

}
