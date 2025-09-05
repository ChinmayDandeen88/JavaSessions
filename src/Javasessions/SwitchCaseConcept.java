package Javasessions;

public class SwitchCaseConcept {

	public static void main(String[] args) {

		//		String browser = "  Chrome  "; 
		//											// < Interview question >
		//											// in switch long,double,float,boolean is not allowed
		//		                               		// byte,short,int is allowed  
		//		
		//		switch (browser.toLowerCase().trim()) { 
		//		case "chrome":
		//			System.out.println("chrome browser is launched....");
		//			break;
		//		case "Firefox":
		//			System.out.println("firefox browser is launched....");
		//			break;
		//		case "safari":
		//			System.out.println("safari browser is launched....");
		//			break;
		//		case "Edge":
		//			System.out.println("edge browser is launched....");
		//			break;
		//		default:
		//			System.out.println("please pass the right browser...");
		//			break;
		//		case "opera":
		//			System.out.println("opera browser is launched....");
		//			break;
		//			
		//		}
		
		char ch = 'Z';	// Interview Question
		
		String alpha = String.valueOf(ch); // 'A' --> "A" 
		
		switch (alpha.toLowerCase()) {
		
		case "a":
			System.out.println(ch + " is vowel..");
			break;
		case "e":
			System.out.println(ch + " is vowel..");
			break; 
		case "i":
			System.out.println(ch+ " is vowel..");
			break;
		case "o":
			System.out.println(ch + "i s vowel..");
			break;
		case "u":
			System.out.println(ch +" is vowel..");
			break;
		default:
			System.out.println(ch + " is consonant");
			break;
		}
		
		// Assignment Question 
//		int ci = 97;
//		switch (ci) {
//		case 'a':
//			System.out.println("hellow ");
//			
//			break;
//
//		default:
//			break;
//		}
	}

}
