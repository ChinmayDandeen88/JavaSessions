package OOP_Abstract;

public class LoginPage extends Page {

	int price = 20;
	
	public LoginPage() {
		System.out.println("Login page(child class)---default constructor being called.....");
	}
	
	public LoginPage(int a) {
		System.out.println("Login page(child class)---one param constructor being called....."+ a );
	}
	@Override
	public void title() {
		System.out.println("Login page --- title()");
	}

	@Override
	public void url() {
		System.out.println("url page --- title()");
	}
	
	@Override
	public void defaultLoadingTime() {
		System.out.println("default loading time is 5 secs....");
	}
	
	public void doLogin(String un, String pwd) {
		System.out.println("enter username is "+ un );
		System.out.println("enter the password"+ pwd );
		System.out.println("click on login button..");
		System.out.println("user is looged in...");
	}
	
	//@Override
	public static void footers() {
		System.out.println("LoginPage footers...");
	}

}
