package StringConcepts;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		String str = "hello hi this is my java code & iam loving the coding part";
		
		System.out.println(str.length());
		
		System.out.println(str.charAt(0)); // h

	//	System.out.println(str.charAt(73)); // String Index out of bound exception 
		
		System.out.println(str.indexOf('h')); // index is 4
		
		System.out.println(str.indexOf('i'));
		
		System.out.println(str.indexOf('i', 2));
		
		// suppose the string is changed
		System.out.println(str.indexOf('i', str.indexOf('i')+1)); // 2nd occurance of i - 11th position
		
		// code for 3rd occurance of i 
		//System.out.println(str.indexOf('i', str.indexOf('i')+1)+1);
		
		System.out.println(str.indexOf("java"));
		System.out.println(str.indexOf("Chinmay")); // it is not available so it gives -1
		
		// contains
		String msg = "I love java programming";
		if(msg.contains("java")) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		System.out.println("-----------------------------------------------------------------");
		String url = "https://www.amazon.in/gp/css/homepage.html?ref_=nav_AccountFlyout_ya";
		if(url.indexOf("https")==0) {
			System.out.println("test is pass");
		}
		if(url.contains("ref_=nav_AccountFlyout_ya")) {
			System.out.println("test is passed here");
		}
		
		// trim
		String t = "    hello selenium     ";
		System.out.println(t.trim());
		
		// replace, removes spaces inbetween words
		String tw = "    hello      selenium     ";
		System.out.println(tw.replace("  ", ""));
		
		String dob = "15-04-1984";
		System.out.println(dob.replace("-", "/"));
		
		// lower case to upper case
		String lc = "i love java programming";
		System.out.println(lc.toUpperCase());
		
		String uc = "I LOVE JAVA PROGRAMMING";
		System.out.println(uc.toLowerCase());
		
		// starts-with/ ends with 
		System.out.println(lc.startsWith("i love"));
		System.out.println(lc.endsWith("programming"));
		
		// equals
		String m1 = "hello selenium";
		String m2 = "hello selenium";
		System.out.println(m1.equals(m2)); // space creates false scenario
		
		// ignore case.
		System.out.println("------------------------------------------");
		String m3 = "hello selenium";
		String m4 = "HelLo SeleNiuM";
		System.out.println(m3.equalsIgnoreCase(m4)); // result is boolean
		
		// split 
		String lang = "Java_Python_Ruby_Selenium";
		String lg[]= lang.split("_");
		System.out.println(lg[0]);
		System.out.println(Arrays.toString(lg));
		
		System.out.println("------------------------------------------");
		String top = "xXSeleniumxXJavaxXAutomationxXXPlaywrightxX"; // interview question
		String x[]= top.split("xX");
		System.out.println(x[1]);
		
		System.out.println("-------------------XXXXX-----------------------");
		
		String data = "Chinmay;Dandeen;Bangalore;Amazon;SDET";
		String d[]= data.split(";");
		for(String e :d) {
			System.out.println(e);
		}
		System.out.println("-------------------^^XXX-----------------------");
		// example with "."
		String data1 = "Chinmay.Dandeen.Bangalore.Amazon.SDET";
		String d1[] = data1.split("\\."); //  java.lang.ArrayIndexOutOfBoundsException:
		System.out.println(d1[0]);
		
		System.out.println("-------------------**XXX**-----------------------");
		String tree = "Chinmay||Dandeen||Bangalore||Amazon||SDET";
		String tr[]= tree.split("\\|\\|");
		System.out.println(tr[0]);
		
		System.out.println("-------------------**XXX**-----------------------");
		
		// String message = "I love java programming"; // I Love "java" programming
		String message = "I love \"java\" programming"; //use the forward slash
		System.out.println(message);
		
		System.out.println("-------------------$$$$$$$$-----------------------");
		String trmsg = "your order id is 12345";
		
		System.out.println(trmsg.substring(6));// prints after 6th position or index
		System.out.println(trmsg.substring(0, 6)); // starts from 0th position ends with last index-1
		System.out.println(trmsg.substring(trmsg.indexOf("is")+3,trmsg.length()));
		
	}

}
