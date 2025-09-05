package ExceptionHandling;

public class Student {



	public static int getMarks(String name ) {

		int marks =-1;

		if(name.contains("Chinmay")) {
			return 90;
		}
		else if(name.contains("Naveen")) {
			return 95;
		}
		else if(name.contains("Modi")) {
			return 85;
		}
		else {

			System.out.println("Student not found....");
			throw new MyException("----student not found----");
		}

	}

public static void main(String[] args) {

	int m1 = getMarks("dodo");
	System.out.println(m1);

	if(m1>=0) {
		System.out.println("print marks sheet...");
	}
	System.out.println("enter the url....");
}

}
