package Numbers;

public class SumOfDigitNumbers {

	public static void main(String[] args) 
	{
		int a = 531;
		int sum = 0;

		while (a > 0) 
		{
		 sum += a % 10; //to extract the last digit, add it to the sum
		  a /= 10; //then remove the digit
		}

		System.out.println("Sum of Digits : " + sum);

	}

}
