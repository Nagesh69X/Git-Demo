package Arrays;

public class LargestElement {

	public static void main(String[] args) 
	{
		// An array storing different ages
		int ages[] = {20, 22, 18, 35, 48, 26, 87, 70, 9};

		/*// Create a 'highest age' variable and assign the first array element of ages to it
		int highestAge = ages[0];

		// Loop through the elements of the ages array to find the highest age
		for (int age : ages) 
		{
		  // Check if the current age is larger than the current 'highest age'
		  if (highestAge < age) 
		  {
		    // If the higher age is found, update 'highest age' with that element
			  highestAge = age;
		  }
		}*/
		
		int largest = ages[0];

		for (int n : ages) {
		  if (n > largest) {
		    largest = n;
		  }
		}

		// Output the value of the highest age
		//System.out.println("The highest age in the array is : " + highestAge);
		System.out.println("The highest age in the array is : " + largest);

	}

}
