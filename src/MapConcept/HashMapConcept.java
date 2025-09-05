package MapConcept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class HashMapConcept { // HashMap is class, there is no index position,where as array list maintain's order 

	// key value : pair
	// name : "Macbook"
	// company : "Apple"
	// price : 60000
	// stock: Instock
	// available :true
	public static void main(String[] args) {
		
		System.out.println("--------------------------------------------------------");
		System.out.println("HashMap Concept");
		HashMap<String,Object> dataMap = new HashMap<String,Object>();
		//     < STRING,CLASSES> 
		//     < STRING,INTEGER,> only 
		dataMap.put("Name", "Macbook");
		dataMap.put("Company", "Apple");
		dataMap.put("price", 60000);
		dataMap.put("stock","Instock");
		dataMap.put("avaiable",true);
		
		System.out.println(dataMap);
		
		String s1 = (String) dataMap.get("Name");
		System.out.println(s1);
		
		int p1 = (int) dataMap.get("price");
		System.out.println(p1);
		
		boolean b1 = (Boolean) dataMap.get("available");
		System.out.println(b1);
		
		
		System.out.println("---------------------------------");
		
		HashMap<String,Integer> StudentMap = new HashMap<String,Integer>();
		StudentMap.put("Chinmay", 100);
		StudentMap.put("peter", 90);
		StudentMap.put("sachin", 99);
		StudentMap.put("laxman", 76);
		StudentMap.put("sachin", 10);
		StudentMap.put(null, 10); // only one null key is allowed
		StudentMap.put(null, 19);
		StudentMap.put("dravid", null);
		
		System.out.println(StudentMap.get("Chinmay"));
		System.out.println(StudentMap.get("laxman"));
		System.out.println(StudentMap.get("naveen")); // gives null 
		System.out.println(StudentMap.get("sachin")); // if duplicates data are available then latest data will be fetched 
		System.out.println(StudentMap.get(null)); // fetches latest null key 
		System.out.println(StudentMap.get("dravid"));
		
		System.out.println(StudentMap); // always prints the null is at first in HashMap
		// HashMap<String,Integer,String> StudentMap1 = new HashMap<String,Integer,String>(); this is wrong
		
		System.out.println("--------------------------------------------------------");
		System.out.println("Linked HashMap Concept"); // Maintains insertion order 
		
		LinkedHashMap<String,Integer> UserMap = new LinkedHashMap<String,Integer>();
		UserMap.put("X", 10);
		UserMap.put("Y", 300);
		UserMap.put("Z", 20);
		UserMap.put("A", 400);
		UserMap.put("B", 30);
		//UserMap.put(null, 30);
		
		System.out.println(UserMap);
		
		System.out.println("--------------------------------------------------------");
		System.out.println("Tree Map Concept"); // sorts the Value is an alphabetical order 
		// null keys are not allowed
		
		TreeMap<String,Integer> TMap = new TreeMap<String,Integer>();
		TMap.put("X", 10);
		TMap.put("Y", 300);
		TMap.put("Z", 20);
		TMap.put("A", 400);
		TMap.put("B", 30);
		System.out.println(TMap);
		
	}

}
