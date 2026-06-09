package Arrays;

public class ArraySum {

	public static void main(String[] args) 
	{
		int[] myArray = {9, 3, 12, 43, 78};
		int sum = 0;

		// Loop through the array elements and store the sum in the sum variable
		for (int i = 0; i < myArray.length; i++) {
		  sum += myArray[i];
		}

		System.out.println("The sum is: " + sum);

	}

}
