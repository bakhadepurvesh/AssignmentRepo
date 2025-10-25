package Basic_Collection_String;

import java.util.Set;
import java.util.HashSet;

public class Qb_12 {
// Create a Set<String> of fruits and print all elements using enhanced for-loop
	public static void main(String[] args) {
	
	 Set<String> fruit = new HashSet<>();
	   
	     fruit.add("mango");
	     fruit.add("orange");
	     fruit.add("apple");
	     fruit.add("watermelon");
	     
	     for(String  update : fruit){
	    	 System.out.println(update); 
	     }
	 
	 
		
	}	
}
