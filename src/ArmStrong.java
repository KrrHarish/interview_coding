
public class ArmStrong {

	public static void main(String[] args) {

		int num = 154;
		int orgNum, rem , result = 0;
		orgNum = num ;

		while(num!=0) {
			rem = num%10;
			result += Math.pow(rem, 3);
			num = num/10;
		}

		if(result==orgNum) {
			System.out.println("is armstrong");
		}
		else {
			System.out.println("is not armstrong");
		}
	}
}
