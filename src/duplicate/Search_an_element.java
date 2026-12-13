package duplicate;

public class Search_an_element {
	
	public static void main(String[] args) {
		
		int[] num = {10,20,30,40};
		int search = 40;
		boolean flag = false;
		
		for(int i=0; i<num.length; i++) {
			if(num[i] == search) {
				System.out.println("found the element : " + num[i]);
				flag = true;
			}
		}
		if(flag==false) {
			System.out.println("not found the element");
		}
	}

}
