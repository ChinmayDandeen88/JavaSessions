package OOP_Encapsulation;

public class Browser {

	public void Launchbrowser() {
		System.out.println("browser will be launching now....");
		CheckbrowserVersion();
		CheckOsCompatiblity();
		CheckRAMSize();
		CheckUpgrade();
		System.out.println("browser is launched....");
	}
	
	private void CheckbrowserVersion() {
		System.out.println("Check Check browser Version");
	}
	
	private void CheckOsCompatiblity() {
		System.out.println("Check Os Compatiblity");
	}
	
	private void CheckRAMSize() {
		System.out.println("Check RAM Size");
	}
	
	private void CheckUpgrade() {
		System.out.println("Check Upgrade");
	}
	

}
