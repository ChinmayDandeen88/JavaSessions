package FunctionsConcept;

public class Student {

	public static void main(String[] args) {
		
		Student s1 = new Student();
		 int m1 = s1.getStudentMarks("chinmay");
		System.out.println(m1);
		
		if(m1>=0) {
			System.out.println("printing the marks sheet....");
		}

	}
	public int getStudentMarks(String studentName) {
		System.out.println("getting student marks..."+ studentName);
		int marks =-1;

		if(studentName.equals("Vaibhav")) {
			int score = 90;
			int negativeMarks = -10;
			marks = score + negativeMarks;
		}

		else if (studentName.equals("sandya")){
			int score = 100;
			int negativeMarks = -5;
			marks = score + negativeMarks;
		}
		
		else if (studentName.equals("meera")){
			int score = 90;
			int negativeMarks = -9;
			marks = score + negativeMarks;
		}
		
		else {
			System.out.println("student not found....." + studentName);
		}
		
		return marks;


	}
}
