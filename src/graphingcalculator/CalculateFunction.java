package graphingcalculator;

import java.util.ArrayList;

public class CalculateFunction {
	

	
	
	
	public Function getFunc(String input) {
		ArrayList<String> computableInput = tokenize(input);
		
		Function func = new Function(computableInput);
		return func;
	}
	
	private ArrayList<String> tokenize(String input) {
	    ArrayList<String> tokens = new ArrayList<>();
	    int index = 0;
	    input = input.trim();
	    
	    if (input.length() > 4 && input.substring(0, 4).equalsIgnoreCase("f(x)")) {
	        input = input.substring(4); // remove "f(x)"
	        int eqIndex = input.indexOf('='); // find '='
	        if (eqIndex != -1) {
	            input = input.substring(eqIndex + 1); // keep everything after '='
	        }
	        input = input.trim();
	    } else if (input.length() > 2 && Character.toLowerCase(input.charAt(0)) == 'y') {
	        int eqIndex = input.indexOf('='); // find '='
	        if (eqIndex != -1) {
	            input = input.substring(eqIndex + 1); // keep everything after '='
	        }
	        input = input.trim();
	    }
	    while (index < input.length()) {
	        char ch = input.charAt(index);

	        if (Character.isWhitespace(ch)) {
	            index++;
	            continue;
	        }

	        // Numbers
	        if (Character.isDigit(ch)) {
	            int i = index + 1;
	            while (i < input.length() && Character.isDigit(input.charAt(i))) {
	                i++;
	            }
	            tokens.add(input.substring(index, i));
	            index = i; // jump past the number
	        }
	        // Operators
	        else if (isOperator(ch)) {
	            tokens.add(Character.toString(ch));
	            index++;
	        }
	        // Variable x
	        else if (ch == 'x') {
	            tokens.add("x");
	            index++;
	        }
	        // Functions / letters
	        else if (Character.isLetter(ch)) {
	            int i = index + 1;
	            while (i < input.length() && Character.isLetter(input.charAt(i))) {
	                i++;
	            }
	            tokens.add(input.substring(index, i));
	            index = i; // jump past the function name
	        }
	        else {
	            // unknown character, skip it
	            index++;
	        }
	    }

	    return tokens;
	}
	
	public static boolean isOperator(char ch) {
		switch (ch) {
		    case '+':
		    case '-':
		    case '*':
		    case '/':
		    case '(':
		    case ')':
		    case '^':
		    	return true;
		}
		return false;
	}
	
	
}

/* 
method createFunc(given string) {

	Array list Int prio
	For every string in given string
		Put the operators prio in int
		
	If negation:
		Create new object with every that comes after it
	
	ArrayList x1
	ArrayList x2
	
	ArrayList1 = prio operator, to the left.






}
 







*/
