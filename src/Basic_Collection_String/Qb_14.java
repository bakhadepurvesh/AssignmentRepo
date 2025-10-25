package Basic_Collection_String;

import java.util.Set;

public class Qb_14 {
//	Create a Set<String> and print all elements whose length is exactly 4
	
	public static void main(String[] args) {
	
		
		   // Create a Set of names
        Set<String> names = Set.of("John", "Anna", "Mike", "Sara", "Tom", "Lily");
		
        for(String a : names){
        	
        	if(a.length() == 4){
        	    System.out.println(a);	
        	}	
        }
        System.out.println("Full List:"+names);
	}	
}
