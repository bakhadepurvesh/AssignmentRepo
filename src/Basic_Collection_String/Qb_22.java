package Basic_Collection_String;

import java.util.List;
import java.util.ArrayList;


public class Qb_22 {

//	Given a List<String> with some names, remove duplicates manually using only
//	List operations (no Set)
	
	public static void main(String[] args) {
	
		// create a first list 
		List<String>list =  new ArrayList<>();
		    list.add("Golang");
		    list.add("Java");
		    list.add("Python");
		    list.add("JavaScript");
		    list.add("Java");
		    list.add("Html");

	     // Create second list stored the element
		 List<String> newList = new ArrayList<>();
		    
		 // Iterate all element by for each loop
		 
		  for(String aList : list){
			  
			    if(!newList.contains(aList)){
			    	  newList.add(aList);
			    }
		  }
		  System.out.println("Old List :"+list);
		  System.err.println("New List :"+newList);  
		    
	}
	
}

/// Debug Code
//1	Golang	false (not found)	Add "Golang"	[Golang]
//2	Java	false (not found)	Add "Java"	[Golang, Java]
//3	Python	false (not found)	Add "Python"	[Golang, Java, Python]
//4	JavaScript	false (not found)	Add "JavaScript"	[Golang, Java, Python, JavaScript]
//5	Java	true (already present)	Skip adding	[Golang, Java, Python, JavaScript]
//6	Html	false (not found)	Add "Html"	[Golang, Java, Python, JavaScript, Html]

