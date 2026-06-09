package Arrays;

public class MergeArray {

	public static void main(String[] args) 
	{
		int[] a = {8, 0, 1};
		int[] b = {4, 8};

		int[] merged = new int[a.length + b.length];

		int idx = 0;
		for (int n : a) merged[idx++] = n;
		for (int n : b) merged[idx++] = n;

		for (int n : merged) {
		  System.out.print(n + " ");
		}

	}

}
