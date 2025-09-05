package ConstructorConcept;

// constructor is having same name as of class 
// constructor don't have any return type
// constructors can have parameters
// constructors are not static
// by constructor we are accessing the class variables or no static members of class by using this keyword
// JVM will create default constructor if there are no constructor defined by user 
// no business logic should not be written in constructor 
// constructor is used to initialize values & does not create unnecessary objects 

public class Employee {


	String name = "NULL";
	int age = 0;
	double salary;
	String dob;
	boolean isActive;
	char gender;

	public Employee(String name, int age) {
		name = name; // this is mapping local variable name to name --> name & age are local variables of employee method             
		age = age; // java gets confused here ---> The assignment to variable name has no effect

		// this.Global_variable_name = Local_variable_name
		this.name = name;
		this.age = age;

	}
	
	public Employee(String name, int age, double salary) {
		
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	public Employee(String name, int age, double salary, String dob, boolean isActive, char gender) {
		
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.dob = dob;
		this.isActive = isActive;
		this.gender = gender;
	}

	//	public Employee() {
	//		System.out.println("constructor with 0 params....");
	//	}
	//	
	//	public Employee(int a) {
	//		System.out.println("constructor with 1 params....");
	//	}
	//	
	//	public Employee(int a, String b) {
	//		System.out.println("constructor with 2 params....");
	//	}

	public static void main(String[] args) {
		//		
		//		Employee e1 = new Employee();
		//		Employee e2 = new Employee(10);
		//		Employee e3 = new Employee(10, "selenium");
		
		Employee e1 = new Employee("Abhi",30);// POST call 
		System.out.println(e1.name + " " + e1.age + " " + e1.salary+ " " + e1.dob + " " + e1.gender + " " + e1.isActive);
		e1.salary=35.6; // update call 
		System.out.println(e1.name + " " + e1.age + " " + e1.salary+ " " + e1.dob + " " + e1.gender + " " + e1.isActive);
		// Retrive call 
		
		
		Employee e2 = new Employee("dandeen",38, 32.43, "15-04-1990", true, 'm'); // post call in API
		System.out.println(e2.name + " " + e2.age + " " + e2.salary+ " " + e2.dob + " " + e2.gender + " " + e2.isActive);
		// Update or patch call 
		e2.salary = 35.5;
		//patch call 
		System.out.println(e2.name + " " + e2.age + " " + e2.salary+ " " + e2.dob + " " + e2.gender + " " + e2.isActive);
		
		// if no default constructor it will show error
		//Employee e2 = new Employee();
		


	}

}
