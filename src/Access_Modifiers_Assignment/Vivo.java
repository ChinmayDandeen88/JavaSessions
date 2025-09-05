package Access_Modifiers_Assignment;

public class Vivo extends Mobile{

	public static void main(String[] args) {
		
		Vivo v = new Vivo();
		v.Mobile_name();
		v.Mobile_model();
		v.Mobile_color();
		// v.Mobile_price(); price variable is private in Mobile class hence cannot be accessed

	}

}
