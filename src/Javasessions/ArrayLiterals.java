package Javasessions;

import java.util.Arrays;

public class ArrayLiterals {

	public static void main(String[] args) {
		
		int a[] = {10,20,30,40,50};
		System.out.println(a[0]);
		System.out.println(a[1]);
		System.out.println(a[2]);
		System.out.println(a[3]);
		System.out.println(a[4]);
		
		//a[5]=60; // ArrayIndexOutOfBoundsException
		//System.out.println(a[5]);
		//System.out.println(a[-1]); // ArrayIndexOutOfBoundsException
		
		System.out.println("============================================");
		// using new keyword 
		int i[] = new int[10];
		
		i[0] = 100;
		i[1] = 200;
		i[2] = 300;
		System.out.println(i[0]);
		System.out.println(Arrays.toString(i));
		i[3] = 400;
		System.out.println(Arrays.toString(i));
		
		System.out.println("============================================");
		
		String browser[] = {"chrome", "firefox", "edge", "safari"};
		System.out.println(Arrays.toString(browser));
		browser[0]="chinmay";
		System.out.println(Arrays.toString(browser));
		
		for(String b:browser) {
			System.out.println(b);
		}
 
		System.out.println("============================================");
		
		Object empData[] = {"chinnu",40,46.5,"M","Amazon"};
		System.out.println(Arrays.toString(empData));
		empData[0]="Chinmay";
		System.out.println(Arrays.toString(empData));
		System.out.println("lenght is "+ empData.length);
		
		//empData[5]="Bangalore";
		//System.out.println(Arrays.toString(empData)); // ArrayIndexOutOfBoundsException
		for(Object h :empData ) {
			System.out.println(h);
		}
		
		// to print array in reverse order using for loop
		
		System.out.println("============================================");
		
		int number[] = {10,20,30,40,50};
		for(int k=number.length-1;k>=0;k--) {
			System.out.println(number[k]);
		}

		// to print array in reverse order using for-each loop
 
		System.out.println("-----------------------------------------");
		int count = number.length-1;
		for(int r : number) {
			r = count;
			System.out.println(number[r]);
			count--;
		}
	}

}
