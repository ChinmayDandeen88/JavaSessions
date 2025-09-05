package Javasessions;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
		
		int i[] = new int[5];
		i[1] = 10;
		i[2] = 20;
		i[3] = 30;
		i[4] = 40;
		
		System.out.println("Length is " + i.length );
		System.out.println("Li " + 0);
		System.out.println("Hi " + (i.length-1));
		
		System.out.println(i[2]);
	// System.out.println(i[5]); // Array out of bound exception

		for(int k=0;k<=i.length-1;k++) {
			System.out.println(i[k]);
		}
		
		
	System.out.println("++++++++++++++++++++++++++++++");
	// for each loop concept
		for(int j:i) {
			
			System.out.println(j);
		}
		
   // using To-string method()
		System.out.println(" printing from to-string()" + Arrays.toString(i));
		
  // example 2:	
		int p[] = new int[50];
		p[0] = 100;
		p[2] = 300;
		p[5] = 500;
		p[49]= 900;
		
		System.out.println(Arrays.toString(p));
		
 // example 3:
		byte b[] = new byte[10];
		System.out.println("prinitng from example 3: "+ Arrays.toString(b));
		b[0] = 100;
		b[3] = 20;
		b[9] = 37;
		System.out.println("prinitng from example 3: "+ Arrays.toString(b));
		
 // example 4:
		double d[] = new double[8];
		System.out.println("prinitng from example 4 : "+ Arrays.toString(d));
		d[6] = 98;
		d[3] = 73;
		d[2] = 43;
		System.out.println("prinitng from example 4 : "+ Arrays.toString(d));
		System.out.println("------------------------------------------------");
		
		for(double f:d) {
			System.out.println(f);
		}
 // example 5:
		System.out.println("------------------------------------------------");
		char h[] = new char[4];
		System.out.println("prinitng from example 5 : "+ Arrays.toString(h));
		h[0] = 'a';
		h[1] = 'B'; // h[2] is missing, default value of char is space 
		h[3] = 'z';
		//h[5] = 's';
		System.out.println("prinitng from example 5 : "+ Arrays.toString(h));
		
		for(char w : h) {
			System.out.println(w);
		}
		
	System.out.println("------------------------------------------------");
	
 // example 6:
	   String browser[] = new String[4];
	   System.out.println("prinitng from example 6 : "+ Arrays.toString(browser));
	   browser[0] = "chrome";
	   browser[1] = "safari";
	   browser[2] = "firefox";
	   browser[3] = "edge";
	   System.out.println("prinitng from example 6 : "+ Arrays.toString(browser));
	   
	   for(String x:browser) {
		   System.out.println(x);   
		   if(x.equals("edge")) {
			   System.out.println("launch edge browser....");
		   }
	   }
	   
	   System.out.println("------------------------------------------");
	   for(int k=0;k<=browser.length-1;k++) {
		   System.out.println(browser[k]);
	   }
	   
	}
	
	
	

}
