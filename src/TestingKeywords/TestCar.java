package TestingKeywords;

public class TestCar {

	public static void main(String[] args) {
		
		BMW b = new BMW(10,20);
		
		System.out.println("-----------------------------------------");
		b.getFinalSpeed();
		
		b.start();
		b.display();
	}

}
