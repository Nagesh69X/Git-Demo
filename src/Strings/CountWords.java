package Strings;

public class CountWords {

	public static void main(String[] args) 
	{
		String words = "One Two Three Four";
		int count = words.split("\\s").length; //The method split breaks the string into an array wherever it finds a space
		System.out.println("Count is : " + count);

	}

}
