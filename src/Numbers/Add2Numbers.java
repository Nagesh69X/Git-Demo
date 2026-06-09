package Numbers;
import java.util.Scanner;

public class Add2Numbers {

	public static void main(String[] args) {
	
	/*int x = 5; Basic Addition
	int y = 10;
		
	int z = x + y;
	int w = y - x;
	int p = x * y;
	int q = y / x;
	
	System.out.println(z);
	System.out.println(w);
	System.out.println(p);
	System.out.println(q);*/
		
    // Taking input from user for addition
	
	int x, y, sum;
	
	Scanner myobj = new Scanner(System.in); //Create a Scanner Object
	
	System.out.println("Enter 1st Number");
	x = myobj.nextInt(); //Reads User Input
	
	System.out.println("Enter 2nd Number");
	y = myobj.nextInt(); //Reads User Input
	myobj.close();
	
	sum = x + y;
	System.out.println("Sum of Numbers is: " + sum);
	
	}

}
