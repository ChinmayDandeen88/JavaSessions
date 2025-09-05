package Javasessions;

public class StringConcatenation {

	public static void main(String[] args) {
		
		int a = 100;
		int b = 200;
		
		String x = "hello";
		String y = "selenium";
		
		System.out.println(a+b);
		System.out.println(x+y);
		System.out.println(a+b+x+y);
		System.out.println(x+y+a+b);
		System.out.println(x+y+(a+b));
		
		float f1 = 32.02f;
		float f2 = 11.03f;
		
		System.out.println(f1+f2);
		System.out.println(f1+f2+x+y);
		
		boolean flag = true;
		System.out.println(flag+x+y); // truehelloselenium
		
		int totalbill = 1000;
		int fee = 200;
		System.out.println("your total paid up money is:"+(totalbill+fee));//your total paid up money is :1200

	}

}
