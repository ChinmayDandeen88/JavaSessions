package FunctionsConcept;

public class PolymorphismConcept {
// 1. poly means many & morphism means forms
// 2. should be done in single class only
// 3. method name should be same but different in params with sequence of parameters are different
// 4. return types doesnot matter 	
	
	// example : car booking,payments,login
	
	public void test() {
		System.out.println("test method with no params.....");
	}
	
	public void test(int a) {
		System.out.println("test method with int as params.....");
	}
	
	public void test(String a) {
		System.out.println("test method with String as params.....");
	}
	
	public void test(int a,String b) {
		System.out.println("test method with int & String as params.....");
	}
	
	public void test(String a,int b) {
		System.out.println("test method with String & int as params.....");
	}
	
	public void test(int a,int b) {
		System.out.println("test method with int & int as params.....");
	}
	
	public static void main(String[] args) {
		
		PolymorphismConcept pc = new PolymorphismConcept();
		pc.test("selenium", 10);
	}

}
