
public class Swap_2_Numbers {
	
	public static void main(String[] args) {
		
		int a = 10, b = 20;
		
		b = a ^ b; // +
		a = b ^ a; // -
		b = b ^ a; // -
		
		System.out.println("a = " + a + ", " + "b = " +b);
	}
	
}
