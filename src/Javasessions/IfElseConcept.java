package Javasessions;

public class IfElseConcept {

	public static void main(String[] args) {

	// example 1: 
		boolean r = true;

		if(r) {
			System.out.println("executing the code....");
		}

		else {
			System.out.println("not executing the code....");
		}

	// example 2: 
		byte a = 10;
		byte b = 20;

		if(a>b) {
			System.out.println("executing the if condition...");
		}
		else
		{
			System.out.println("executing the else condition...");
		}

	// example 3: nested If condition
		int num = 70;

		if(num>=90) {
			System.out.println(" ypu maybe eligible for schlorships");
			if(num>=95) {
				System.out.println("you are in grade A");
			}
			if(num==100) {
				System.out.println("you are super and is eligible for scholarship with having grade A++");
			}
		}
		else {
			System.out.println("you are not elegible for scholarships");
			if(num <= 90) {
				System.out.println("you are in grade B");
				if(num<=80) {
					System.out.println("you are in grade C");
					if(num<=35) {
						System.out.println("Boss you are fail...");
					}

				}
			}
		}

	// example 4 : if -- else if -- else
		System.out.println("if else scenario......................................");
		
		String browser = "opera";
		
		if(browser.equals("chrome")) {
			System.out.println(" chrome browser is launched....");
		}
		else if(browser.equals("firefox")) {
			System.out.println("firefox browser is launched....");
		}
		else if(browser.equals("edge")) {
			System.out.println("edge browser is launched....");
		}
		else if(browser.equals("safari")) {
			System.out.println("safari browser is launched....");
		}
		else {
			System.out.println("please pass the right browser");
		}
			
	}
}




