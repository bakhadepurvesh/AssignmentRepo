package Basic_Collection_String;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Qb_24 {

//	Given a List<Integer> and a Set<Integer> , print all elements from the list
//	that are not present in the set.
	
	public static void main(String[] args) {
		// List 
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		// Set
		Set<Integer> setList = new HashSet<>();
		   setList.add(4);
		   setList.add(2);
		 
		   List<Integer> neList = new ArrayList<>();
		   
		   for(int a : list){
			   
			      if(!setList.contains(a)){
			    	    neList.add(a); 
			      }
			   
			   }
		      System.out.println(neList);
		   }
		
	}


/// Debug this code 

//| Iteration | `a` (from list) | `setList.contains(a)` | Condition `!setList.contains(a)` | Action              | `neList` after action |
//| --------- | --------------- | --------------------- | -------------------------------- | ------------------- | --------------------- |
//| 1         | 1               | false                 | true                             | Add `1` to `neList` | [1]                   |
//| 2         | 2               | true                  | false                            | Skip                | [1]                   |
//| 3         | 3               | false                 | true                             | Add `3` to `neList` | [1, 3]                |
//| 4         | 4               | true                  | false                            | Skip                | [1, 3]                |
//| 5         | 5               | false                 | true                             | Add `5` to `neList` | [1, 3, 5]             |



