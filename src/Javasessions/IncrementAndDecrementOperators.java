package Javasessions;

public class IncrementAndDecrementOperators {

	public static void main(String[] args) {
		
		// post increment 
		int a = 1;
		int b = a++;
		System.out.println(a);
		System.out.println(b);
		
		
		int m = -99;
		int n = m++;
		System.out.println(m);
		System.out.println(n);
		
		int p=10;
		System.out.println(p++);
		
		int total = 10;
		System.out.println(++total);
		System.out.println(total);
		
		// post decrement --
		
		int g = 2;
		int h = g--;
		System.out.println(g);
		System.out.println(h);
		
		// pre decrement
		int x = 3;
		int y = --x;
		
		System.out.println(x);
		System.out.println(y);
				
		int bill = 200;
		System.out.println(--bill);
		System.out.println(bill--);
		System.out.println(bill);

	}

}
