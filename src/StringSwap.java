import java.util.ArrayList;
import java.util.List;


class HelloWorld 

{
    public static void main(String[] args) {
      
      List<String> stringList = new ArrayList<>();
      stringList.add("Hello");
      stringList.add("world");
      
      for(int i=0; i<stringList.size(); i++){
    	  
    	  String orginal = stringList.get(i);
    	  
    	  if(orginal.length()>=2) {
    		  
    		  char firstChar = orginal.charAt(0);
    		  char lastChar = orginal.charAt(orginal.length()-1);
    		  
    		  String swapped = lastChar + orginal.substring(1, orginal.length()-1) + firstChar ;
    		  
    		  stringList.set(i, swapped);
    	  }
          
      }
      
      System.out.println(stringList);
      
    }
}