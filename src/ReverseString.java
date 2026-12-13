
public class ReverseString {
	
	public static void main(String[] args) {
		
		String orgnStr = "helloo";
		String revStr = "";
		
		for(int i=0; i<orgnStr.length() ; i++) {
			
			revStr = orgnStr.charAt(i) + revStr ;
		}
		
		System.out.println(revStr);
	
	
	if(orgnStr.equals(revStr)) 
	{
		System.out.println("is palindrome");
	}
	else 
	{
		System.out.println("is not palindrome");
	}

}
}
