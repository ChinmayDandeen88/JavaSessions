package ClassConcept;

public class AssignmentClassConcept {
// interview question 
	
	String name;
	int age;
	String city;
	
	
	public static void main(String[] args) {
		
		User u1 = new User();
		u1.name ="Chinmay";
		u1.age = 2;
		u1.city ="Bangalore";
		
		User u2 = new User();
		u2.name ="Dandeen";
		u2.age = 3;
		u2.city ="Pune";
		
		User u3 = new User();
		u3.name ="sachin";
		u3.age = 4;
		u3.city ="Gudur";
		
		User u4 = new User();
		u4.name ="Laxman";
		u4.age = 5;
		u4.city ="Singapore";
		
		
		u1=u2=u3=u4;
		System.out.println("--------------------1st below ---------------------");
		System.out.println(u1.name + " " + u1.age + " " + u1.city);
		System.out.println(u2.name + " " + u2.age + " " + u2.city);
		System.out.println(u3.name + " " + u3.age + " " + u3.city);
		System.out.println(u4.name + " " + u4.age + " " + u4.city);
		
//		System.out.println("--------------------2nd below ---------------------");
//		u1=u2;
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		System.out.println("--------------------3rd below ---------------------");
//		u2=u3;
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		System.out.println("--------------------4th below ---------------------");
//		u3=u4;
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//		
//		System.out.println("--------------------5th below ---------------------");
//		u4=u1;
//		System.out.println(u1.name + " " + u1.age + " " + u1.city);
//		System.out.println(u2.name + " " + u2.age + " " + u2.city);
//		System.out.println(u3.name + " " + u3.age + " " + u3.city);
//		System.out.println(u4.name + " " + u4.age + " " + u4.city);
//

	}

}
