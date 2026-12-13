import java.util.Arrays;

public class SecondLargestNumber {
	
	public static void main(String[] args) {
		
		int arr[] = {10,20,30,90,50,60,80,5};
		
		Arrays.sort(arr);
		
		int secondLargest = arr[arr.length-2];
		System.out.println(secondLargest);
		
		int secondSmallest = arr[1];
		System.out.println(secondSmallest);
	
	}
}