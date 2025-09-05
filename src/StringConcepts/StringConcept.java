package StringConcepts;


// String Immutable : cannot change the value once it is created..
public class StringConcept {

	public static void main(String[] args) {
		
		String s = "hello";
		System.out.println(s+"world");
		System.out.println(s);
		System.out.println(s+"testing");
		System.out.println(s);
		
		
		String t = "selenium";
		t = t+"Automation";
		System.out.println(t);

	}

}
