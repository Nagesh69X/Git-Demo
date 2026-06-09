package Strings;

public class StringToArray {
	public static void main(String args[])
	{
		// Create a string
		String myStr = "Hello";

		// Convert the string to a char array
		char[] myArray = myStr.toCharArray();

		// Print the first element of the array
		//System.out.println(myArray[0]);
		
		// Print array elements
		for (char i : myArray) 
		{
		  System.out.println(i);
	    }
	}
}
