
public class Max_and_Min {
	
	public static void main(String[] args) {
		
		int[] num = {10,20,30,40,50};
		int max = num[1];
		
		for(int i=0; i<num.length; i++) {
			
			if(num[i]>max)
			{
				max = num[i];
			}
		}
	
		System.out.println(max);
	}
}