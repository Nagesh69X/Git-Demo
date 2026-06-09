package Arrays;

public class SecondLargest {

	public static void main(String[] args) 
	{
		// An array storing different ages
		int ages[] = {20, 22, 18, 35, 48, 26, 87, 70, 9};
		
		Integer first = null, second = null;

		for (int n : ages) 
		{
		  if (first == null || n > first) 
		  {
		    second = first;
		    first = n;
		  } 
		  else if ((second == null || n > second) && n != first) 
		  {
		    second = n;
		  }
		}

		if (second != null) 
		{
		  System.out.println("Second largest : " + second);
		} else 
		{
		  System.out.println("No distinct second largest value.");
		}



	}

}
