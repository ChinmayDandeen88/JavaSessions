package TestingKeywords;

public class BMW extends Car{

	int speed = 200;
	
	public BMW() {
		System.out.println("BMW child class default constructor is called....");
	}
	
	public BMW(int i) {
		//super(i); // if i have written super(), it will not go to parent class default constructor & it should be 1st stmt
		System.out.println("BMW child class parameterized constructor is called...." + i);
	}
	
	public BMW(int i,int j) {
		//super(i); // if i have written super(), it will not go to parent class default constructor & it should be 1st stmt
		System.out.println("BMW child class parameterized constructor is called...." + (i+j));
	}
	
	
	public void getFinalSpeed() {
		
		int Carspeed = super.speed;
		System.out.println("Car speed will be from Car Class -- >"+ Carspeed);
		System.out.println(speed);	
	}
	
		@Override
		public void start() {
			super.start();
			System.out.println("BMW start()----car");
		}
		
		public void display() {
			System.out.println("--------------------------------------");
			System.out.println(super.speed);
			System.out.println(speed);
			super.start();
			super.stop();
			start();
		}
	
}
