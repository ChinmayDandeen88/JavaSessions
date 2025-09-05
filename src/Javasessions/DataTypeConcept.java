package Javasessions;

public class DataTypeConcept {

	public static void main(String[] args) {

		// Data Types
		// 1. primitive data types : memory size is fixed,
		// 2. non primitive data types : objects, arrays,class, interface,collections 

		// Numeric type 
		// 1. Integral Value 
		// 1.a : Integer : byte,short,int,long
		// 1.b : Floating-type : float,double

		// 1.c Character type : char
		// 1.d Boolean Type : true/false

		// 1. byte :8 bits 
		// range : -128 to 127
		byte b = 10;
		b = 20;
		System.out.println(b);

		// 2. short --> size : 2 bytes 2*8 bits = 16bits
		// range : -32768 to 32767 => 2^15 to 2^15-1

		short sh = 32767;

		// 3. int --> size : 4 bytes 4*8bits = 32 bits
		// range : -2147483648 to 2147483647 => 2^31 to 2^31-1
		int salary = 1000000;

		// 4. long  --> size 8 bytes 8*8 = 64 bits
		// range : -2^63 TO 2^63 
		long t = 676767676767l; // L or l --> attach l to that


		// 5. float --> takes size 4 bytes : size 4 * 8 = 32 bits
		// after (.dot) it will take 6-7 digits
		float c1 = 15.677f;
		System.out.println(c1);

		// 6. double -- > size 8 bytes so, 8*8 = 64 bits
		// after (.dot) it takes 15 decimal digits
		double d = 12222.345544544545;

		
	
		// char : single chararcter only 
		// cannot right 2 digits or character 
		// size : 2 bytes --> 2*8 = 16 bits --> to store unicode values
		// range : a-z,A-Z,0-9
		char c ='m';
		System.out.println(c);
		
		// boolean
		// size : 1bit -- > no range 
		boolean flag = true;
		boolean flag1 = false;

		System.out.println(false);
	}

}
