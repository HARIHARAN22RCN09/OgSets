package problems;
import java.util.*;


public class FindBigKey{
	public static void main(String[]args) {
		System.out.println("Find the  \"Key\" which is contains \"Biggest Value\" from the HashMap");
        
		HashMap<String,Integer> hm = new HashMap<>();
	    hm.put(new String("A"),1);
	    hm.put(new String("B"),2);
	    hm.put(new String("C"),3);
	    hm.put("D",6);
	    System.out.println(hm);
	    
       String k = "";
       int v = 0;
       for(Map.Entry<String,Integer> me:hm.entrySet()){
    	   
    	   String Key = (String)me.getKey(); 
    	   int Value = (int)me.getValue();
    	   if(Value <v) {
    		   k=Key;
    	   }
       }
       
       System.out.println(k);
	}
	
}