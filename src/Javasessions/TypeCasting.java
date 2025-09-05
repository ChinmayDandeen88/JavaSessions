package Javasessions;

public class TypeCasting {

	public static void main(String[] args) {
		
		byte b1 = 10;
		byte b2 = 20;
		// byte b3 = b1+b2;
		// System.out.println(b3);
		
		// narrowing concept
		//1.
		int p=20;
		byte m = (byte)p;
		System.out.println(m); 
		
		//2.
		short k = 1000;
		byte j = (byte)k;
		System.out.println(j);

		//3.
		int a = -200;
		byte b = (byte)a;
		System.out.println(b);
	
		System.out.println("=================");
		
		byte price = 100;
		short p1 = price;
		int p2 = price;
		long p3 = price;
		float p4 = price;
		double p5 = price;
		
		System.out.println(price);
		System.out.println(p1);
		System.out.println(p2);
		System.out.println(p3);
		System.out.println(p4);
		System.out.println(p5);
		
		System.out.println("*****************");

		double bmi = 200.33;
		
		float bmf = (float)bmi;
		System.out.println(bmf);
		
		long bml = (long)bmi;
		System.out.println(bml);
		
		int bmI = (int)bmi;
		System.out.println(bmI);
		
		short bms = (short) bmi;
		System.out.println(bms);
		
		byte bmb = (byte) bmi;
		System.out.println(bmb);
		
		System.out.println("*****************");
		
		char ch = 'b';
		
		byte cb = (byte)ch;
		System.out.println(cb);
		
		short cs = (short) ch;
		System.out.println(cs);
		
		int ci = ch;
		System.out.println(ci);
		
		long cl = ch;
		System.out.println(cl);
		
		float cf = ch;
		System.out.println(cf);
		
		byte number = 065; // octal number 
		System.out.println(number);
		
	}

}
