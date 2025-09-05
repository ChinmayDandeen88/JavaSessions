package FunctionsConcept;

public class Browser {

	// Acceptance criteria
	// launch the browser
	// input param : String browser name
	// logic : launch the browser
	// return : boolean
	// if browser not found return false

	public boolean launchBrowser(String browserName) {
		System.out.println("trying to luanch browser "+ browserName);
		boolean isLaunched = true;	

		switch (browserName.toLowerCase().trim()) {

		case "chrome":
			System.out.println("chrome is launched....");
			break;

		case "firefox":
			System.out.println("firefox is launched....");
			break;
			
		case "edge":
			System.out.println("edge is launched....");
			break;
			
		case "safari":
			System.out.println("safari is launched....");
			break;

		default:
			System.out.println("browser is not found,please give right browser..");
			isLaunched = false;
			break;
		}
		return isLaunched;

	}
	
	public boolean launchMyBrowser(String browserName) {
		
		System.out.println("trying to luanch browser "+ browserName);

		switch (browserName.toLowerCase().trim()) {

		case "chrome":
			System.out.println("chrome is launched....");
			return true;
			
		case "firefox":
			System.out.println("firefox is launched....");
			return true;
			
		case "edge":
			System.out.println("edge is launched....");
			return true;
			
		case "safari":
			System.out.println("safari is launched....");
			return true;

		default:
			System.out.println("browser is not found,please give right browser..");
			return false;
		}
		
	}
	public static void main(String[] args) {

		Browser obj = new Browser();
		boolean flag = obj.launchBrowser("CHROME  ");
		if(flag) {
			System.out.println("enter the application url....");
		}
		else {
			System.out.println("donot enter the application url...");
		}
		
		boolean t = obj.launchMyBrowser("opera");
		if(t) {
			System.out.println("enter the application url....");
		}
		else {
			System.out.println("donot enter the application url...");
		}

	}

}
