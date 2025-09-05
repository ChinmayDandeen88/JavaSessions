package Javasessions;

public class LoopsConcept {

	public static void main(String[] args) {

		// example : 1	
		int i = 1;
		while(i<=10) {
			System.out.println(i);
			i++;
		}
		System.out.println("============================");

		// example 2: 

		while(true) {
			System.out.println("welcome to prestige jindal city....");
			break;
		}
		System.out.println("hello world...");

		System.out.println("============================");

		// example 3:
		int t = 1;
		while(t<=10) {
			System.out.println(t);
			if(t==5) {
				System.out.println("you are in for loop");
				break;
			}
			t++;
		}   
		System.out.println("============================");	
		// example 4:
		int r = 1;
		while(r<=100) {
			System.out.println(r);
			if(r%5 == 0) {
				System.out.println("printing hello of for loop..");
			}
			r++;
		}
		System.out.println("===========**************=================");	 

		// example 5:
		int num = 1;
		while(num<=10) {
			if(num%2 == 0) {
				System.out.println(num + " is even number ");
			}
			else {
				System.out.println(num + " is odd number ");
			}
			num++;
		}

		System.out.println("===========$$$$$$$$$$$$$$$=================");	 
		
		// example 6:print all ASICs value in table 
		
		char ch = 'A';
		while(ch<='Z') {
			System.out.println(ch + " = " + (int)ch);
			ch++;
		}
	}

}
