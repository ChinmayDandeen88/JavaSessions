package Javasessions;

public class MathOperators {

	public static void main(String[] args) {
		
		System.out.println(9.1/0); // Infinity ---> important
		System.out.println(9.0/0.0);
		System.out.println(0.0/0); // NaN not a number 
		
		System.out.println(20%7);
		// System.out.println((byte)20/0); gives Arithmetic exception
	}

}
