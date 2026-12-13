import java.util.Arrays;

public class sortThe2Arrays {
	
	public static void main(String[] args) {
		
		int arr1[] = {1,2,3,5,6};
		
		int arr2 = 4;
		
		int arr3[] = new int[arr1.length+1];
		
		for(int i=0; i<arr1.length;i++) 
		{
			 arr3[i] = arr1[i];
		}
		
		arr3[arr1.length] = arr2;
		
		Arrays.sort(arr3);
		
		System.out.println(Arrays.toString(arr3));
	}
}
