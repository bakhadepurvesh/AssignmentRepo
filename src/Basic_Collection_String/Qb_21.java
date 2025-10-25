package Basic_Collection_String;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

public class Qb_21 {

//	Create a List<Integer> with some duplicate numbers. Convert it to a
//	Set<Integer> and print both to show difference
	
	public static void main(String[]args){
		
		List<Integer>list = new ArrayList<>();
		   list.add(10);
		   list.add(11);
		   list.add(12);
		   list.add(10);
		   list.add(14);
		   
		    System.out.println("List : "+list);
		   
		    Set<Integer> print = new HashSet<>(list);
		      
		     System.out.println("Set : "+print);    
	}
}
