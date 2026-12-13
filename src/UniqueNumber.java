
public class UniqueNumber {
	
	public static void main(String[] args) {
		
	
//		
//		A = [1,1,1,2,3,1,5,6], k = 1
//				output = [2,3,5,6]
//
//				int[] intArray = new int[]{1,1,1,2,3,1,5,6}; 
		
		int[] arr = new int[]{1,2,3,4,1,5,1,7,9};
		int k = 1;
		
		for(int i=0; i<arr.length;i++) 
		{
			if(arr[i]!=k) {
				System.out.println(arr[i]);
			}
		}
	}

}
