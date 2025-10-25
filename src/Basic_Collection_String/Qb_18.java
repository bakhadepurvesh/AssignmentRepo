package Basic_Collection_String;

import java.util.Set;
import java.util.HashSet;

public class Qb_18 {
	
//	Create a Set<Integer> and print only prime numbers from it.
	
	public static void main(String[] args) {
		
		// find out this program error after some time ago we find out the problem
		Set<Integer> primeNumber = Set.of(1,2,3,4,5,6,7,8,9,10);
		    
		     int a=0;
		    
		    for( int num : primeNumber) {
		    	
		        boolean numPrime=true;
		        
		    	 if(num<1){
			          continue;
		    	 }else { 
		           for(int i=2; i<num; i++) {	        	   
		    		    if(num%i==0) {
		    		    	a=num;
		    			   numPrime= true;
		    			   break;
		    		  }  
		           }
		    	} 
		    }
		    System.out.println("Prime Number:"+a);
	}
}
