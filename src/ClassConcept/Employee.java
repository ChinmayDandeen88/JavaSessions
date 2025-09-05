package ClassConcept;

public class Employee {
	
	String name;
	String desgination;
	int id;
	String dept;
	boolean isPermanent;

	public static void main(String[] args) {
		
		Employee obj = new Employee();
		System.out.println(obj.name);
		System.out.println(obj.desgination);
		System.out.println(obj.id);
		System.out.println(obj.isPermanent);
		
		System.out.println("-------------------------------");
		
		obj.name = "Chinmay";
		obj.desgination = "Manager";
		obj.id = 100;
		obj.isPermanent = true;
		
		System.out.println(obj.name);
		System.out.println(obj.desgination);
		System.out.println(obj.id);
		System.out.println(obj.isPermanent);
		
		System.out.println("-------------------------------");
		
		Employee e = new Employee();
		e.name ="Dandeen";
		e.desgination = "SDET";
		e.id = 200;
		e.isPermanent = false;
		
		System.out.println(e.name);
		System.out.println(e.desgination);
		System.out.println(e.id);
		System.out.println(e.isPermanent);
		
		// object with out reference name 
		System.out.println("-------------------------------");
		Employee e2 = new Employee();
		e2 = null;
		// e2.name ="Abhishek";
		//System.out.println(e2.name); // NullPointerException
		
	}

}
