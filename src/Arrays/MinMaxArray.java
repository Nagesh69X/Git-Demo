package Arrays;

public class MinMaxArray {

	public static void main(String[] args) 
	{
		// An array storing different ages
		int ages[] = {20, 22, 18, 35, 48, 26, 87, 70, 9};
		

int max = ages[0];
int min = ages[0];

for (int n : ages) {
  if (n > max) {
    max = n;
  }
  if (n < min) {
    min = n;
  }
}

System.out.println("Max: " + max);
System.out.println("Min: " + min);

	}

}
