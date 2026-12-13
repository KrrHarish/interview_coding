
public class Even_and_Odd {
	
	public static void main(String[] args) {
	
	int num = 123456789;
	int even_count = 0;
	int odd_count = 0;
	
while(num>0)
	
{
		
		int rem = num%10;
		if(rem%2 == 0)
		{
			even_count++;
//			System.out.println("even numbers" + rem);
		}
		else
		{
			odd_count++;
//			System.out.println("odd numbers :" + rem );
		}
	
	num = num/10;

}

System.out.println(even_count +","+ odd_count);

}
	
}
