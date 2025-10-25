package Basic_Collection_String;

import java.util.Set;
import java.util.HashSet;

public class Qb_19 {
//	Create a Set<String> and check how many strings contain the substring “ing”.
	public static void main(String[] args) {
	
		       int checkCount =0;
		
		Set<String>check= new HashSet<>();
		    check.add("Running");
		    check.add("Reading");
		    check.add("Playing");
		    check.add("ingcing");
		    check.add("Singing");
		
		
		     for(String a : check){
		    	 
		    	 if(a.contains("ing")) {
		    		 checkCount++;   
		    	 } 
		     }
		      System.out.println("check how many strings contain the substring is :"+checkCount);
		    
	}
}
