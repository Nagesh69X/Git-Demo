package Strings;

public class RemoveWhitespaces {

	public static void main(String[] args) {
		/*String text = "   J av a   ";
		String trimmed = text.trim();

		System.out.println(trimmed);
		//System.out.println(text);*/
		
		
		String text = "  Java \t is \n fun  ";
		String noSpaces = text.replaceAll("\\s+", "");

		System.out.println(noSpaces); // "Javaisfun"
		//System.out.println(text);
	}

}
