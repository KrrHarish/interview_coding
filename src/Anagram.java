import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Anagram {
	public static void main(String[] args) {
		
		String str1 = "Silent";
		String str2 = "Listenf";
		
		if(areAnagrams(str1, str2)) {
			System.out.println(str1 + "," + str2 + " are Anagrams");
		}
		else {
			System.out.println(str1 + "," + str2 + " are not Anagrams");
		}
	}
	
	public static boolean areAnagrams(String str1, String str2) {
		
		str1 = str1.replaceAll("\\s", "").toLowerCase();
		str2 = str2.replaceAll("\\s", "").toLowerCase();
		
		if(str1.length()!= str2.length()) {
			return false;
		}
		
		char[] charArray1 = str1.toCharArray();
		char[] charArray2 = str2.toCharArray();
		
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		
		return Arrays.equals(charArray1, charArray2);
		
//		Map<Character, Integer> anagram = new HashMap<>();
//
//        // Count character frequencies in str1
//        for (char ch : str1.toCharArray()) {
//        	anagram.put(ch, anagram.getOrDefault(ch, 0) + 1);
//        }
//
//        // Decrement character frequencies in str2
//        for (char ch : str2.toCharArray()) {
//            int ana = anagram.getOrDefault(ch, 0);
//            if (ana == 0) {
//                // Character not present in str1 or frequency exhausted
//                return false;
//            }
//            anagram.put(ch, ana - 1);
//        }
//
//  
//        // All character frequencies matched
//        return true;
	}

}
