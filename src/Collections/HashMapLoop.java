package Collections;

import java.util.HashMap;

public class HashMapLoop {

	public static void main(String[] args) 
	{
		 HashMap<String, String> capitalCities = new HashMap<String, String>();
		    capitalCities.put("England", "London");
		    capitalCities.put("Germany", "Berlin");
		    capitalCities.put("Norway", "Oslo");
		    capitalCities.put("USA", "Washington DC");
		    
		    //Print keys
		    for(String i : capitalCities.keySet())
		    {
		    	System.out.println(i);
		    }
		
		   /* //Print Values
		    for(String i : capitalCities.values())
		    {
		    	System.out.println(i);
		    }*/
		    
		/*//Print Keys and Values   
		for (String i : capitalCities.keySet()) 
		{
		  System.out.println("key: " + i + " value: " + capitalCities.get(i));
		}*/
	}

}
