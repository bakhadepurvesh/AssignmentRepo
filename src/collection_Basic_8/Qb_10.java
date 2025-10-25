package collection_Basic_8;

import java.util.Arrays;
import java.util.List;

public class Qb_10 {
// Create a List<String> of names and print the name with the longest length.
	public static void main(String[] args) {
	     
		 String countlong="";
	 List<String> list =Arrays.asList("pune","mumbai","delhi","Amravati","nagpur");
		
	     for(String update : list){
	        if(update.length()> countlong.length()){
	        	countlong=update;
	        } 	
	     }
	     System.out.println("longest length name is: "+countlong);	
	}
}
