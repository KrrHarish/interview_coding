
public class ReverseWord {
	
	public static void main(String[] args) {
		
		String orgnStr = "i love java";
		String[] words = orgnStr.split(" ");
		String revStr = " ";
		
		for(int i=words.length-1; i>=0 ; i--) {
			
			revStr = revStr + words[i] + " ";
		}
		
		System.out.println(revStr);
		
	}

}