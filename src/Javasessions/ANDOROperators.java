package Javasessions;

public class ANDOROperators {

	public static void main(String[] args) {
		
		boolean c1 = true;
		boolean c2 = false;
		boolean c3 = true;
		boolean c4 = true;
		
		if(c1 & c2 & c3 && c4) { // if any one is false, then result is false 
			System.out.println("Hi Java....");
		}
		else {
			System.out.println("bye java");
		}
		
		
		if( c1 | c2 | c3 | c4) { // if anyone is true, then result is true
			System.out.println("Hi python...");
		}
		else {
			System.out.println("Bye Python......");
		}
		
		if( c1 || c2 || c3 || c4) { // if anyone is true, then result is true
			System.out.println("Hi python++...");
		}
		else {
			System.out.println("Bye Python......");
		}
		
		// interview question Q1
		int a = 100;
		int b = 300;
		int c = 500;
		
		if(a>b && a>c) {
			System.out.println("printing a is greator among all");
		}
		else if (b>a && b>c) {
			System.out.println("printing b is greator among all");
		}
		else {
			System.out.println("printing c is greator among all");
		}
			

	}

}
