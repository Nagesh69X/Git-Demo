package Strings;
import java.util.HashMap;

public class CountCharacterFrequency {

	public static void main(String[] args) {
		 String text = "Nagesh";
		    HashMap<Character, Integer> freq = new HashMap<>();

		    for (char c : text.toCharArray()) {
		      freq.put(c, freq.getOrDefault(c, 0) + 1);//get the current count of this character, or 0 if it hasn't been seen yet.
		    }

		    System.out.println(freq);
		  
	}

}
