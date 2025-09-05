package OOP_Interface;


// interface cannot have method body
// just method declaration
// no business logic can be implemented 
// object of interface cannot be allowed 
// below methods are also called as abstract methods-no method body-also called as abstraction-we are hiding the implementation 

public interface USMedical extends WHO {

	int MIN_FEE = 100; // Interface variables are static in nature
	
	public void PhysioServices();
	
	public void OncologyServices();
	
	public void dentalSevices();
	
	public void EmergencyServices();
	
	
	// after JDK 1.8 there are 2 changes
	
	//1.  we can have static method with method body : this is not abstract method
	public static void PrintBilling() { // static method cannot be over riding in other class
		System.out.println("billing section of US ...");
	}
	
	//2. we can default method with method body - business logic can be written this is  on static  
	// defalut method is only for Interface 
	default void medicalrecords() {
		System.out.println("us medical records....");
	}
}

