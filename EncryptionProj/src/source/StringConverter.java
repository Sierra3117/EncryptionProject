package source;

import java.util.ArrayList;
import java.util.List;
 
public class StringConverter {
 
    public static List<Integer> convertString(String input) {
        List<Integer> vals = new ArrayList<>();
        if (input == null) {//Nothing case
            return vals; 
        }
        for (int i = 0; i < input.length(); i++) {
        	char component = input.charAt(i); 	
        	if (Character.isLetter(component)) {//Capital
        		if (Character.isUpperCase(component)) {
            		System.out.println("String Postion (LU): " + i);
            		int number = component - 38;
                    vals.add(number);	
        		}
            	else//LowerCase 
            	{
            		System.out.println("String Postion (L): " + i);
            		int number = component - 'a' + 1;
                    vals.add(number);	
            	}
        	}
        	else if(Character.isDigit(component)) {//Number
        		System.out.println("String Postion (N): " + i);
        		int TEMP = input.charAt(i)+4;
        		vals.add(TEMP);
        	}
        	else {
        		System.out.println("Invalid Character: " +  i) ;

        	}
        	
        }
		return vals;
    }
    
/*    
    public static void main(String[] args) {
        String input = "Ibrahimm13/";
        List<Integer> result = convertString(input);
        System.out.println("Input: " + input);
        System.out.println("Converted numbers (a=1, z=26): " + result);
    }
    */
}
