package StringConcepts;

public class StringReverse {
// interview question 

	public static String reverse(String str) {

		int len;
		
		try {
			len = str.length();
		}

		catch(NullPointerException e) {
			return str;
		}

		if(len ==1 || len == 0) {
			return str;
		}

		String rev ="";

		for(int i=len-1;i>=0;i--) {
			rev = rev + str.charAt(i);
		}
		return rev;

	}

	public static void main(String[] args) {

		String s1 = reverse("Chinmay");
		System.out.println(s1);

		String s2 = reverse("Selenium");
		System.out.println(s2);

		String s3 = reverse("T");
		System.out.println(s3);

		String s4 = reverse("");
		System.out.println(s4);

		String s5 = reverse(null);
		System.out.println(s5);

	}

}
