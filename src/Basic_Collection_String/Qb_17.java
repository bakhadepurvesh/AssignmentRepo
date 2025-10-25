package Basic_Collection_String;

import java.util.Set;
import java.util.HashSet;

public class Qb_17 {
//Create a Set<String> and print the total number of vowels across all strings in the set
	
	public static void main(String[] args) {
		
		 Set<String> word = new HashSet<>();
		    word.add("Indo-European language family");
		    
		     int countVowel=0;
		     
		    for(String a :word){
		    	for(int i=0;i<a.length();i++) {
		    	    char ch = a.charAt(i);
		    
		    	if(ch =='a'|| ch =='e'||ch=='i'|| ch =='o'||ch=='u'){
		             countVowel++;
		    	}
		}	
      }
		 System.out.println("Total number of Vowels all String is: "+ countVowel);   
   }	    
}

