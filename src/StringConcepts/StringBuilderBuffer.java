package StringConcepts;

public class StringBuilderBuffer {

	public static void main(String[] args) {
		
		
		StringBuilder sb = new StringBuilder("Selenium");
		sb = sb.append("Automation");
		System.out.println(sb);
		
		System.out.println("----------------------");
		
		StringBuffer st = new StringBuffer("SeleniumRC");
		System.out.println(st);
		st.append("tool");
		System.out.println(st);
		
		System.out.println("----------------------");

		String s ="Chinmay";
		s.concat("Dandeen");
		System.out.println(s); // because s object is still pointing to chinmay string
		
		System.out.println("----------------------");
		
		StringBuilder sb1 = new StringBuilder("Selenium");
		sb1.append("with new selenium");
		System.out.println(sb1);
		
		System.out.println("----------------------");
		
		String sr = new String("restapi");
		sr.concat("automation");
		System.out.println(sr);
		
		
		
		
		
		
	}

}
