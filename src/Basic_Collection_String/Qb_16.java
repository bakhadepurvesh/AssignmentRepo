package Basic_Collection_String;

import java.util.HashSet;
import java.util.Set;

public class Qb_16 {
//Create a Set<Integer> and check if a specific number (e.g. 10) exists in the set
//	without using contains() (using loop).
	
	public static void main(String[] args) {
			
	 Set<Integer> numbers = new HashSet<>();
	   numbers.add(23);	
	   numbers.add(33);
	   numbers.add(43);
	   numbers.add(13);
	   numbers.add(101);
	       int liVal =10;
	     boolean valHave = false;
	    
	    for(int num:numbers){
	    	
	       if(num==liVal){
	    	     valHave = true;
	    	     break;
	       }
	    }
	      if(valHave){
	    	  System.out.println("Found the Value");
	      }
	      else {
	    	System.err.println("Not Found the value ");  
	      }
	}
}
