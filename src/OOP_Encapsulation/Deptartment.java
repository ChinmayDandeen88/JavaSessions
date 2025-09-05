package OOP_Encapsulation;

public class Deptartment {

	public static void main(String[] args) {
		
		//Employee e1 = new Employee();
		Employee e1 = new Employee("ViratKholi", 36, 1.5, true); // using constructor which is acting as setter
		System.out.println(e1.getName());
		
		
        e1.setName("JisteshS");
//		e1.setAge(10);
//		e1.setSalary(35.6);
//		e1.setActive(true);
		
		System.out.println(e1.getName() + " " + e1.getAge() + " " + e1.getSalary() + " " + e1.isActive());

	}

}
