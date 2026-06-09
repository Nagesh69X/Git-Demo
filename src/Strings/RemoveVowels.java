package Strings;

public class RemoveVowels {

	public static void main(String[] args) 
	{
		String text = "Nagesh Chirag Ruchit Bala";

		String result = text.replaceAll("[aeiouAEIOU]", "");
		
		System.out.println(result);

	}

}
