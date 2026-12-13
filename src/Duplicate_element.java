public class Duplicate_element {
	
	public static void main(String[] args) {
		
		String[] str = {"java", "C", "c++", "java"};
		boolean flag = false;
		
		for(int i =0 ; i<str.length-1; i++) {
			for(int j = i+1; j<str.length; j++) {
				if(str[i] == str[j]) {
					System.out.println("found the dupliacte element : " + str[i]);
					flag = true;
				}
			}
		}
		if(flag == false) {
			System.out.println("element not found");
		}
	}
}
