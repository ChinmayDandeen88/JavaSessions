package Javasessions;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		
		// ArrayList is class -> Maintains order & index based  
		
		ArrayList ar = new ArrayList();
		ar.add(100);
		ar.add(200);
		ar.add(300);
		System.out.println(ar.size());
		ar.add(400);
		ar.add(500);
		ar.add(12.8);
		System.out.println(ar.size());
		System.out.println(ar);
		
		System.out.println(ar.get(0)); // 100
		System.out.println(ar.get(5)); // 12.8
		// System.out.println(ar.get(6)); // IndexOutOfBoundsException 
		
		
		// to retrive all the values using for loop 
		System.out.println("-----------------------------------------");
		for(int i =0;i<ar.size();i++) {
			System.out.println(" The elements of array is "+ ar.get(i));
		}
		
		System.out.println("-----------------------------------------");
		
		// use ArrayLists as Generic's --> Integer is Non-primitive 
		// Syntax:ArrayList<Integer> Variable = new  ArrayList<Integer>();
		
		ArrayList<Integer> Studentmarks = new ArrayList<Integer>();
		Studentmarks.add(100);
		Studentmarks.add(200);
		Studentmarks.add(300);
		System.out.println(Studentmarks.get(2));
		System.out.println(Studentmarks);

		// for-each loop
		System.out.println("-----------------for-each loop------------------------");
		for(Integer e : Studentmarks) {
			System.out.println(e);
		}
		
		// example 3 : empdata = { name,age,salary,gender,IsActive }
		System.out.println("-----------------example------------------------");
		ArrayList<Object> empData = new ArrayList<Object>();
		empData.add("Chinmay");
		empData.add(40);
		empData.add(35.5);
		empData.add("M");
		empData.add(true);
		System.out.println(empData);
		
		// for each-loop
		for(Object f :empData) {
			System.out.println(f);
		}
		
	}

}
