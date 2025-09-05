package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

// compile time exception example also known as checked exceptions 
public class Browser {

	public static void main(String[] args) {
		
		System.out.println("open the browser...");
		try {
			Thread.sleep(5000);
		} 
		catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		System.out.println("close the browser...");

		try {
			FileInputStream file = new FileInputStream("/chinmaydan.txt");
		} 
		
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
	}

}
