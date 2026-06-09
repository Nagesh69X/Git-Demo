package Arrays;

public class ArrayAverage {

	public static void main(String[] args) 
	{
		int[] myArray = {9, 3, 12, 43, 78};
		float sum = 0;
		int length = myArray.length;

		// Loop through the array elements and store the sum in the sum variable
		for (int i = 0; i < myArray.length; i++) {
		  sum += myArray[i];
		}
		
		// Calculate the average by dividing the sum by the length
		float avg = sum / length;

		System.out.println("The Average is : " + avg);

	}

}
