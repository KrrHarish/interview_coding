
public class MissingNumber {

	public static void main(String[] args) {
		
		int[] num = {1,2,3,4,5,7,8,9};
		int sum1 = 0;

		for(int i=0; i<num.length;i++) {
			sum1 = sum1 + num[i];
		}

		int sum2 = 0;
		for(int i=0; i<=9;i++) {
			sum2 = sum2 + i;
		}

		int sum = sum2 - sum1;

		System.out.println(sum);
	
	}
}
