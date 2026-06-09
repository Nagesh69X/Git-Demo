package Strings;

public class CountDigits {

	public static void main(String[] args) 
	{
		String text = "Nagesh was born on 20th Dec 1995";
		int count = 0;

		for (char c : text.toCharArray()) {
		  if (Character.isDigit(c)) {
		    count++;
		  }
		}

		System.out.println("Digits: " + count);

	}

}
