package OOP_Abstract;

public abstract class Page {

	int price = 10;
	
	public abstract void title();
	public abstract void url();
	
	Page(){
		System.out.println("page(abstract class)---deafult constructor being called.....");
	}
	
	public Page(int a) {
		System.out.println("page(abstract class)---one param constructor being called....."+ a );
	}
	
	public final void displayLogo() {
		System.out.println("Logo for all pages....");
	}
	
	public void defaultLoadingTime() {
		System.out.println("default loading time is 10 secs....");
	}
	
	public static void footers() {
		System.out.println("Page footers...");
	}
	
}
