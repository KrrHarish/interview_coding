
public class First_Repeating_element {
	
	public static void main(String[] args) {
		
		int[] num = {8,2,3,4,5,3,1,2};
		
		int firstRepeated = findFirstRepeatedNumber(num);
		
		 if (firstRepeated != -1) {
			 
	            System.out.println("The first repeated number is: " + firstRepeated);
	        } else {
	            System.out.println("There is no repeated number in the list.");
	        }
	}
	
		
		private static int findFirstRepeatedNumber(int[] num) {
		
		for(int i=0; i<num.length-1;i++) {
			
			for(int j=i+1; j<num.length; j++) {
				
				if(num[i]==num[j]) {
					
					return num[i];
					
				}
			}
		}
		return -1;
	}

}
