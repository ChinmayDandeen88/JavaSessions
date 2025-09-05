package DataConversion;

public class Employee {

	public static void main(String[] args) {
		
		String a = "100";
		System.out.println(a);
		
		int x = Integer.parseInt(a);
		System.out.println(x);
		
		
		String b = "11A";
		System.out.println(b);
		
		// int y = Integer.parseInt(b); // NumberFormatException
		int y = Integer.parseInt(b.replace("A", "")); // makes 11A --> 11
		System.out.println(y+20);
		
		// String to double 
		
		String price = "90.33";
		System.out.println(price);
		
		double d = Double.parseDouble(price);
		System.out.println(d + 20);
		
		// int to string 
		int finalAmount = 1000;
		String amt = String.valueOf(finalAmount);
		System.out.println(amt+20); // how to check it is string or not 
		
		// double to string 
		System.out.println("-------------------------------------");
		double test = 98.332;
		String ds = String.valueOf(test);
		System.out.println(ds+23);
		
		// string to boolean 
		System.out.println("-------------------------------------");
		String remote = "true";
		
		if(Boolean.parseBoolean(remote)) {
			System.out.println("run the test cases...");
		}
		else
			System.out.println("donot run the test cases...");
		
		// boolean to string 
		System.out.println("-------------------------------------");
		boolean flag = false;
		String fg = String.valueOf(flag);
		System.out.println(fg.length());
		
	}

}
