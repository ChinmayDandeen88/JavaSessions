package OOP_Abstract;

public class WebTest {

	public static void main(String[] args) {
		
		LoginPage lp = new LoginPage(10);
		lp.title();
		lp.url();
		
		lp.displayLogo(); // encapsulation concept
		lp.defaultLoadingTime();
		lp.doLogin("admin", "admin123");
		
		Page.footers();
		
		System.out.println(lp.price);
		
		System.out.println("...............Top casting...................");
		Page p= new LoginPage(); // child class object referred to abstract parent reference variable
		p.title();				 // all parent abstract methods can be accessed 
		p.url();				 // but cannot access individual methods of child class - doLogin() cannot be accessed
		p.displayLogo();
		p.defaultLoadingTime();
		p.footers();
		LoginPage.footers();
		
		System.out.println(p.price); // variables cannot be overridden it fetches parents abstract price
		
		
		

	}

}
