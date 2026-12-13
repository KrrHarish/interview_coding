package duplicate;

public class ArmStrong {
	
	public static void main(String[] args) {
		
		int num = 154;
		int orgNum, rem = 0, result = 0;
		orgNum = num ;
		
		while(orgNum!=0) {
			rem = orgNum%10;
			result += Math.pow(rem, 3);
			orgNum = orgNum/10;
		}
		
		if(result==num) {
			System.out.println("is armstrong");	
		}
		else {
			System.out.println("is not armstrong");
		}	
	}
}
