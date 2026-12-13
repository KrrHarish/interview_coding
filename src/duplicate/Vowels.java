package duplicate;

public class Vowels {
	
	 public static void main(String[] args) 
	 {
	        String inputString = "Hello Wordi";
	        System.out.println(FindMyVowels(inputString));
	    }
	    
	    public static String FindMyVowels(String str)
	    {
	        str = str.toLowerCase();
	        StringBuilder vowels = new StringBuilder() ;
	        
	        for(int i=0 ; i<str.length(); i++)
	        {
	            char ch = str.charAt(i);
	            if(ch == 'a' || ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u' )
	            vowels.append(ch).append(" ");
	            
	        }
	        
	        return vowels.toString().trim();
	    }

}
