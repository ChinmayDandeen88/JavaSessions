package Javasessions;

import java.util.ArrayList;

public class ArrayListPartTwo {

	public static void main(String[] args) {
		
		ArrayList<String> StudentName = new ArrayList<String>();
		StudentName.add("chinmay"); //0
		StudentName.add("sachin"); //1
		StudentName.add("Laxman"); //2
		StudentName.add("Virat"); //3
		StudentName.add("dravid");//4
		StudentName.add("Naveen");//5
		
		System.out.println(StudentName.size());
		System.out.println(StudentName);
		StudentName.remove(3); // removes the data from index position
		System.out.println(StudentName.size());
		System.out.println(StudentName);
		StudentName.remove("dravid"); // removes the particular name
		System.out.println(StudentName);
		StudentName.set(3, "Lokesh"); // sets means it will replace 
		System.out.println(StudentName);
		StudentName.add("Naveen"); // add the particular name at the last
		System.out.println(StudentName);
		StudentName.add(3, "Goutham"); // adds the name at 3rd index
		System.out.println(StudentName);
		StudentName.add(3, "Gouthami"); // adds the name at 3rs index & pushes the data further
		System.out.println(StudentName);

		
		System.out.println("==========================");
		ArrayList<Integer> marks = new ArrayList<Integer>();
		marks.add(1);// 0
		marks.add(2);// 1
		marks.add(3);// 2
		marks.add(4);// 3
		System.out.println(marks);
		System.out.println(marks.size());
		marks.remove(2); // removes the index 
		System.out.println(marks); // 1,2,4
		
		// to remove the particular value
		marks.remove((Object)2);
		System.out.println(marks); // 1,4 
		marks.removeAll(marks); // removes the complete list
		System.out.println(marks);
		
		
	}

}
