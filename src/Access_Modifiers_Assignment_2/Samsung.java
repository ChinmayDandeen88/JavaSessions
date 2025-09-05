package Access_Modifiers_Assignment_2;

import Access_Modifiers_Assignment.Mobile;

public class Samsung extends Mobile {

	public static void main(String[] args) {
		
		Samsung s = new Samsung();
		s.Mobile_name(); // public member in mobile class
		s.Mobile_model();// protected member in mobile class
		// s.Mobile_Price(); is private in mobile class - hence cannot be accessed
		// s.Mobile_color(); is default in mobile class - hence cannot be accessed
		

	}

}
