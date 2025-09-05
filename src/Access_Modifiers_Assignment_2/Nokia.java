package Access_Modifiers_Assignment_2;

import Access_Modifiers_Assignment.Mobile;

public class Nokia {

	public static void main(String[] args) {
		
		Mobile m = new Mobile();
		m.Mobile_name(); // mobile name is public 
		// m.Mobile_model(); // cannot be accessed as it is protected also it is not extending the Mobile class 
		// m.Mobile_price(); it is private
		//m.Mobile_color(); // it is default 
		

	}

}
