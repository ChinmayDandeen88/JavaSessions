package Javasessions;

public class TwoDimArray {

	public static void main(String[] args) {
		
		String data[][] = {
				{ "macbook","macbookpro","apple","Instock"}, // row 0
				{ "imac","iMAC","apple","Instock","null"},  // row 1
				{ "samsung","samsung monitor","samsung","Instock"}, // row 2
				{ "cannon","DSLR","cannon","Instock"} // row 3
		};
		
		System.out.println(data.length);
		System.out.println(data[0][0]);
		System.out.println(data[3][1]); // cannon's data
		
		// accessing data from for loop
		
		for(int i=0;i<=data.length-1;i++) {
			for(int j=0;j<=data.length-1;j++) {
				System.out.print(data[i][j] + " ");
			}
			System.out.println();
		}
				          
		// accessing the data using for-each loop
		
		System.out.println("=====================Hi=======================");
		for(String[] k : data) {
			for(String l:k) {
				System.out.print(l + " ");
			}
			System.out.println();
		}
			
		// printing the above data in reverse order - pending 
	}

}
