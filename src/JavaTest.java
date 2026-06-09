import java.util.Scanner;

public class JavaTest {

	public static void main(String[] args) 
	{
		Scanner itm = new Scanner(System.in);
	    System.out.println("Enter number of items : ");
	    int num = itm.nextInt();
	    itm.nextLine(); // consume leftover newline
	    
	    String [] items = new String[num]; //Create array for items
	    int count = 0;
	    
	    // Add items
		System.out.println("Enter items to purchase");
		
		for(int i=0; i<num; i++)
		{
			items[i]=itm.nextLine();
			count++;
		}
		
		// Display items added
        System.out.println("Shopping List :");
		        for (String item : items) 
		        {
		            System.out.println(item);
		        }
		
		// Display count
		System.out.println("Total items added : " + count);
		
		// Search for an item
		while(true)
		{
		System.out.println("Enter item to search (or type 'exit' to stop): ");
		String src = itm.nextLine();
		
		//Exit Condition
		if(src.equalsIgnoreCase("exit"))
		{
			System.out.println("Search Ended");
			break;
		}
		
		boolean found = false;
		
		for(int i=0; i<count; i++)
		{
			if(items[i].equalsIgnoreCase(src))
			{
				found = true;
				break;
			}
		}
		
		//Result
		if(found)
		{
			System.out.println(src + " is present in the list");
		}
		else
		{
			System.out.println(src + " is not present in the list");
		}
		}
		itm.close();
	}

}
