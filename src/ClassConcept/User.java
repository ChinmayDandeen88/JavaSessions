package ClassConcept;

public class User {

	String name;
	int age;
	String city;
	
	
	public static void main(String[] args) {
		
		User u1 = new User();
		u1.name ="Chinmay";
		u1.age = 40;
		u1.city ="Bangalore";
		
		User u2 = new User();
		u2.name ="Dandeen";
		u2.age = 41;
		u2.city ="Pune";
		
		User u3 = new User();
		u3.name ="naveen";
		u3.age = 42;
		u3.city ="Helsignborg";
		
		System.out.println("--------------------1st below ---------------------");
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);
		
		System.out.println("-------------------2nd below ----------------------");
		
		u1 = u2;
		
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);

		System.out.println("---------------3rd below --------------------------");
		
		u2 = u3;
		
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);
		
		System.out.println("------------------4th below -----------------------");
		
		u3 = u1;
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);
	}

}
