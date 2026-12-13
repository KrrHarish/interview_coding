//
//public class ProblemSolving {
//	
//	public static void main(String[] args) {
//		
////		1) Given string JavaLearning2024, extract the only number, and write a logic?
////				Input - JavaLearning2024
////				Output - 2024
//		
//		String str = "JavaLearning2024";
//		StringBuilder numbers = new StringBuilder();
//		
//		for(int i=0; i<str.length(); i++) {
//			char ch = str.charAt(i);
//			
//			if(Character.isDigit(ch)) {
//				
//				numbers.append(ch);
//				
//			    }
//			}
//		System.out.println(numbers);
//		
//	}
//
//}




//public class ProblemSolving{
//	public static void main(String[] args) {
//		
////		2) Given input in array {3,1,5,7,8,1} print only alternate number?
////				Input - {3,1,5,7,8,1}
////				Output – 3,5,8
//		
//		int arr[] = {3,1,5,7,8,1};
//		
//		for(int i=0; i<arr.length;i+=2) {
//			
//			System.out.println(arr[i]);
//		}
//		
//	}
//}




//import java.util.HashSet;
//import java.util.Set;
//
//public class ProblemSolving
//{
//	public static void main(String[] args) {
//
////		Finding Common Elements in Arrays:
////			Integer[] a1 = {1,2,3,2,1};
////			Integer[] a2 = {1,2,3};
////			Integer[] a3 = {1,2,3,4};
////			Output: {1,2,3}
//
//
//		int arr1[] = {1,2,3,2,1};
//		int arr2[] = {1,2,3};
//		int arr3[] = {1,2,3,4};
//
//		Set<Integer> commonElements = new HashSet<>();
//
//		for(int i=0; i<arr1.length;i++)
//		{
//			boolean isCommon = true;
//
//			for(int j=0; j<arr2.length; j++)
//			{
//				if(arr1[i] == arr2[j]) {
//
//				for(int k=0; k<arr3.length; k++) {
//
//					if(arr1[i] == arr3[k])
//					{
//						commonElements.add(arr1[i]);
//						break;
//					}
//				}
//				break;
//				}
//			}
//		}
//		System.out.println(commonElements);
//
//
//
//	}
//}




//public class ProblemSolving{
//	
//	public static void main(String[] args) {
//		
////		 Printing a Pattern:
////			 Code to print the pattern
////			*
////			* *
////			* * *
////			* * * *
////			* * * * * 
//		
//		int n = 5;
//		
//		for(int i=1; i<=n; i++)
//		{
//			for(int j=1; j<=i; j++) 
//			{
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//		
//	}
//}



//public class ProblemSolving
//{
//	public static void main(String[] args) {
//
//		String str ="I am Java developer I am proud of it java";
//
//		String[] str2 = str.split(" ");
//
//		for(int i=0; i<str2.length;i++)
//		{
//			for(int j=i+1; j<str2.length; j++)
//			{
//				if(str2[i].equals(str2[j])) {
//					System.out.println(str2[i]);
//					break;
//
//				}
//			}
//		}
//
//	}
//}




//public class ProblemSolving{
//
//	public static void main(String[] args) {
//		// Code to find occurrences of each character in a given string
//		// Input: Pratiima
//
//		String str = "Pratiima";
//
//		for(int i=0; i<str.length(); i++)
//		{
//			char ch = str.charAt(i);
//
//			for(int j=i+1; j<str.length(); j++)
//			{
//				if(str.charAt(j)==ch)
//				{
//					System.out.println(ch);
//
//				}
//			}
//		}
//	}
//}


import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ProblemSolving {
	public static void main(String[] args) {
		String str = "banana";
		Map<Character, Integer> countMap = new HashMap<>();
		Stack<Character> occurrences = new Stack<>();
		int count = 0;

		for (char ch : str.toCharArray()) {
			countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
			if (countMap.get(ch) == 2) {   // fires exactly once per character
				occurrences.push(ch);
				count++;
			}
		}
		System.out.println(occurrences + ":" + count);
	}
}

//import java.util.LinkedHashMap;
//import java.util.Map;
//
//public class ProblemSolving {
//	public static void main(String[] args) {
//		String str = "banana";
//		Map<Character, Integer> countMap = new LinkedHashMap<>();
//
//		for (char ch : str.toCharArray()) {
//			countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
//		}
//
//		for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
//			if (entry.getValue() > 1) {
//				System.out.println(entry.getKey() + ": " + entry.getValue());
//			}
//		}
//	}
//}







