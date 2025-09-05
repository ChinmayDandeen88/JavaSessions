package ExceptionHandling;

public class Factory {

	public static void main(String[] args) {
		
		String browser = "Opera";
		switch (browser) {
		
		case "Chrome":
			System.out.println("chrome browser is opened");
			break;
		case "Firefox":
			System.out.println("Firefox browser is opened");
			break;
		case "safari":
			System.out.println("safari browser is opened");
			break;
		case "edge":
			System.out.println("edge browser is opened");
			break;	
			
		default: 
			System.out.println("please provide correct browser");
			throw new RuntimeException("===Invalid browser===");
		}
		
		System.out.println("enter the url...");
		System.out.println("open the browser...");
		System.out.println("close the browser...");

	}

}
