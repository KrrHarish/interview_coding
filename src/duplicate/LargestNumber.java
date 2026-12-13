package duplicate;

public class LargestNumber {
	
	public static void main(String[] args) {
		
		int a=10, b=50,c=30;
		int largest = c>(a>b?a:b)?c:(a>b?a:b);
		
		System.out.println(largest);
	}

}
