package FunctionsConcept;

import java.util.ArrayList;

public class Customer {

	
	public ArrayList<String> getProductList(String name) {
		
		System.out.println("getting the product list of customer :" +name);
		
		ArrayList<String> ProductList = new ArrayList<String>();
		
		if(name.equals("ramya")) {
			ProductList.add("vivo");
			ProductList.add("iPhone16");
			ProductList.add("Macbookpro");
			ProductList.add("Ipad");
		}
		
		else if(name.equals("Chinmay")) {
			ProductList.add("vivo15");
			ProductList.add("iPhone16pro");
			ProductList.add("Macbookpro++");
		}
		
		else if(name.equals("Rashmi")) {
			ProductList.add("samsung");
		}
		
		else {
			System.out.println("no customer found....");
		}
		
		return ProductList;	
		
	}
	public static void main(String[] args) {
		
		Customer c1 = new Customer();
		ArrayList<String> PrList = c1.getProductList("Rashmi");
		System.out.println(PrList);
		System.out.println(PrList.size());
		

	}

}
