package Strings;
import java.util.Set;
import java.util.HashSet;

public class CountVowels {

	public static void main(String[] args) 
	{
		String text = "Nagesh Chirag Ruchit";
		
		/*int count = 0;

		for (char c : text.toLowerCase().toCharArray()) 
		{
		  if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') 
		  {
		    count++;
		  }
		}*/
		
		Set<Character> vowels = new HashSet<>();
	    for (char v : new char[]{'a','e','i','o','u'}) {
	      vowels.add(v);
	    }

	    int count = 0;
	    for (char c : text.toLowerCase().toCharArray()) {
	      if (vowels.contains(c)) {
	        count++;
	      }
	    }
		

		System.out.println("Vowels: " + count);

	}

}
