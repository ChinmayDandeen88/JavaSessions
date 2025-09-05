package OOP_Encapsulation;

public class Employee { // POJO --> Plan Old Java Object in postman 

	private String name = "ChinmayDandeen";
	private int age;
	private double salary;
	private boolean isActive;

	// using constructor setting the data
	public Employee(String name, int age, double salary, boolean isActive) {
		
		
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isActive = isActive;
	}

	// setter & getter
	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public int getAge() {

		return age;
	}

	public void setAge(int age) {
		if(age>=20) {
			this.age = age;
		}
		else {
			System.out.println("user age is less than 20,hence cannot create user...");
		}
	}
	

	public double getSalary() {
			return salary;
		}

	public void setSalary(double salary) {
			this.salary = salary;
		}

	public boolean isActive() {
			return isActive;
		}

	public void setActive(boolean isActive) {
			this.isActive = isActive;
		}

	public static void main(String[] args) {

			//		Employee e1 = new Employee();
			//		e1.name = "Jistesh";

		}

	}
