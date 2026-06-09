package Numbers;

public class ReverseNumber {

	public static void main(String[] args) 
	{
		int num = 1234;
		int reversed = 0;

		while (num != 0) {
		  int digit = num % 10; //gives us the last digit (4, then 3, then 2, then 1)
		 reversed = reversed * 10 + digit; //We add this digit to reversed, making the new number grow step by step.
		  num /= 10; //removes the last digit from the original number.
		}

		System.out.println("Reversed : " + reversed);

	}

}
