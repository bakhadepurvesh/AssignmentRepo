package Basic_Collection_String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Qb_23 {
//	Given two List<String> objects, print common elements (intersection) using
// enhanced for-loop.
	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("Amravati","Nagpur","thane","Pune","Mumbai","Nashik");
		
		List<String> listNew = Arrays.asList("Vashim","Nager","Thane","Mumbai","Shegaon");
		
		List<String> uniqueList = new ArrayList<>();
		
		  for(String a :list){
			  for(String b:listNew) {
				  
				   if(listNew.contains(a) && !uniqueList.contains(a)){
					  uniqueList.add(a);
				   }
			  }
		  }
		 System.out.println("List"+uniqueList);
	}
}

///    logic 
//if(a.equalsIgnoreCase(b)){
//	  uniqueList.add(a);
// }
