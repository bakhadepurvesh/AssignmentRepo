package Basic_Collection_String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Qb_25 {
//	Create a List<String> and a Set<String> 
//Print elements that are present in both.
	
	public static void main(String[] args) {
		
		List<String>list = Arrays.asList("Pune","Amravati","Nagpur","Nashik");
		   
		Set<String> li = new HashSet<>();
		 li.add("mumbai");
		 li.add("Katevadi");
		 li.add("pune");
		 li.add("Shegon");
		 
		 List<String>neList = new ArrayList<>();
		 
		 for(String first : list) {
			 for(String second : li) {
				 
				 if(li.contains(first)){
					neList.add(first);
				 } 
			 }
		 }
		  System.out.println(neList);		 
	}
	
}

// the output not show properly okay 
