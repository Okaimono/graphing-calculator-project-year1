package graphingcalculator;

import java.util.ArrayList;


public class Function {
	
	// tracks the function of the function object
	
	private String func = null;
	
	// lists which the function class will later on use to figure out what the operator the new function object will be.
	
	private ArrayList<String> tokens;
	
	private ArrayList<Integer> prio;
	
	
	// Creates operand class, which cracks the function, if it has other functions inside of itself, exponents, or regular numbers.
	
	public static class Operand {
		Function func;
		Double number;
		Boolean isVar;
		
		Operand(Function func) {
			this.func = func;
		}
		
		Operand(Double number) {
			this.number = number;
		}
		
		Operand(Boolean isVar) {
			this.isVar = isVar;
		}
	}
	
	// an array list of operands, every function class will have operands in them.
	
	private ArrayList<Operand> operands = new ArrayList<>();
	
	// this is the last function, which takes an input x, 
	
	public Double inputVariable(double x) {
		
		
		Double firstVal = null;
		Double secondVal = null;
		
		
		// get the first val and second val to then use later to calculate.
		Operand op = operands.get(0);
		
		if(func == null) {
			return getResult(op, x);
		}
		
		firstVal = getResult(op, x);
		
		if (operands.size() > 1) {op = operands.get(1);}
		secondVal = getResult(op, x);
		

		Double result = null;
		
		if (firstVal != null) {
			
			if (func.equals("()")) {
				return firstVal;
				
			} else if (func.equals("(-)")) {
				return 0 - firstVal;
			}
			else if (Character.isLetter(func.charAt(0))) {
				this.func = this.func.toLowerCase();
				result = functionCall(firstVal);
				// Function call, e.g. sin(x), etc.
				
			} else {
				if (secondVal != null) {
					result = arithmeticCall(firstVal, secondVal);
				}
			}
		}
		
		return result;
		
	}
	
	// checks if the operand is either a double, an X variable, or another function (ex. like sin(x) inside parentheses) and returns the calculated variable, if its a function it calls another input variable, with input x.
	
	private Double getResult(Operand op, double x) {
		Double val = null;
		
		if (op.func != null) {
			val = op.func.inputVariable(x);
			
		} else if (op.number != null) {
			val = op.number;
			
		} else if (op.isVar != null){
			val = x;
		}
		return val;
	}
	
	
	private Double functionCall(Double firstVal) {
		Double result = null;
	    switch (func) {
	        // Trig functions
	        case "sin": result = Math.sin(firstVal); break;
	        case "cos": result = Math.cos(firstVal); break;
	        case "tan": result = Math.tan(firstVal); break;

	        case "csc": result = 1 / Math.sin(firstVal); break;
	        case "sec": result = 1 / Math.cos(firstVal); break;
	        case "cot": result = 1 / Math.tan(firstVal); break;

	        // Arc trig functions
	        case "arcsin": result = Math.asin(firstVal); break;
	        case "arccos": result = Math.acos(firstVal); break;
	        case "arctan": result = Math.atan(firstVal); break;

	        // Exponential/logarithmic
	        case "exp": result = Math.exp(firstVal); break;
	        case "ln": result =  Math.log(firstVal); break;
	        case "log": result = Math.log10(firstVal); break;

	        // Root functions
	        case "sqrt": result = Math.sqrt(firstVal); break;
	        case "cbrt": result = Math.cbrt(firstVal); break;
	        case "abs": result = Math.abs(firstVal); break;
	    }
	    if (result.isNaN()) {
	    	return null;
	    }
	    return result; // if function not recognized
	}
	
	private Double arithmeticCall(Double firstVal, Double secondVal) {
		
		Double result = null;
		switch (func) {
			case "+": result = firstVal + secondVal; break;
			case "-": result = firstVal - secondVal; break;
			case "*": result = firstVal * secondVal; break;
			case "/": result = firstVal / secondVal; break;
			case "^": result = Math.pow(firstVal, secondVal); break;
		}
		if(result.isNaN()) {
			return null;
		}
		return result;
	}
	
	
	private void getPrio() {
		
		prio = new ArrayList<>();
		
		int i = 0;
		
		while (i < tokens.size()) {
			
			if (tokens.get(i).equals("+") || (tokens.get(i).equals("-") && !checkIfNegative(tokens, i))) {
				prio.add(6);
				i++;
			}
			
			else if (tokens.get(i).equals("*") || tokens.get(i).equals("/")) {
				prio.add(5);
				i++;
			}
			
			else if (tokens.get(i).equals("-")) {
				prio.add(4);
				i++;
			}
			
			else if (tokens.get(i).equals("^")) {
				prio.add(3);
				i++;
			}
			
			else if (tokens.get(i).length() > 0 && Character.isLetter(tokens.get(i).charAt(0))) {
				prio.add(2);
				i++;
			}
			
			else if (tokens.get(i).equals("(")) {
				
				while (!tokens.get(i).equals(")")) {
					prio.add(1);
					i++;
				}
				prio.add(1);
				i++;
			}
			else {
				prio.add(0);
				i++;
			}
			
		}
		
	}
	
	private int index() {
		
		int max = prio.get(0);
		int index = 0;
		
		System.out.println(prio.toString());
		
		for (int i = 0; i < prio.size(); i++) {
			
			int num = prio.get(i);
			
			if (num >= max) {
				max = num;
				index = i;
			}
		}
		return index;
	}
	
	private void setOperator(int a) {
		
	int index = index();
			
		switch (prio.get(index)) {
			
			// should return +, -, *, /, (-), ^, function(x), (). 
			case 6: 
				func = tokens.get(index);
				break;
			case 5:
				func = tokens.get(index);
				break;
			case 4:
				func = "(-)";
				break;
			case 3:
				func = "^";
				break;
			case 2:
				func = tokens.get(index);
				break;
			case 1:
				func = "()";
				break;
		}
	}
	
	private void setFunc() {
		
		int index = index();
		setOperator(index);

		// if the func has two seperate operands, this divides the operands tokens to be later used into two seperate arraylists to be further parsed seperated by the operator.
		
		ArrayList<String> tokens1 = new ArrayList<String>();
		ArrayList<String> tokens2 = new ArrayList<String>();


		if (func.equals("()")) {
			tokens.remove(0);
			tokens.remove(tokens.size() - 1);
			
			for (int i = 0; i < tokens.size(); i++) {
				tokens1.add(tokens.get(i));
			}
			
		} else if (func.equals("(-)")) {
			
			tokens.remove(index);
			prio.remove(index);
			
			int tempSize = tokens.size();
			
			while(tempSize != 0) {
				
				String token = tokens.get(index);
				tokens1.add(token);
				
				tokens.remove(index);
				prio.remove(index);
				tempSize--;
			}
			
		}
		
		else if (func.equals("+") || func.equals("-") || func.equals("*") || func.equals("/") || func.equals("^") ) {
			
			if (index > 0) {
		        tokens1.addAll(tokens.subList(0, index));
		    }
		    
		    // Add all tokens to the right of the operator to tokens2
		    if (index + 1 < tokens.size()) {
		        tokens2.addAll(tokens.subList(index + 1, tokens.size()));
		    }
			
		} else if (tokens.size() > 0){
			
			
			tokens.remove(index);
			prio.remove(index);
			
			do {
				String token = tokens.get(index);
				
				tokens1.add(token);
				tokens.remove(index);
				prio.remove(index);
				
			} while (tokens.size() != 0);
		}
		addOperands(tokens1, tokens2);
	}
	
	// With the newly parsed operand arraylists, we can now figure out what operands will be created accordingly.
	
	private void addOperands(ArrayList<String> tokens1, ArrayList<String> tokens2) {
		
		
		if (tokens1.size() > 1) {
			
			Function tempFunc = new Function(tokens1);
			
			Operand op = new Operand(tempFunc);
			operands.add(op);
			
		} else if (tokens1.size() == 1){
			
			if (tokens1.get(0).equals("x")) {
				
				Operand op = new Operand(true);
				operands.add(op);
				
				
			} else {
			
				double db = Double.parseDouble(tokens1.get(0));
				
				Operand op = new Operand(db);
				operands.add(op);
				
			}
		}
		//checks tokens2
		
		if (tokens2.size() > 1) {
			
			Function tempFunc = new Function(tokens2);
			
			Operand op = new Operand(tempFunc);
			operands.add(op);
			
		} else if (tokens2.size() == 1){
			
			if (tokens2.get(0).equals("x")) {

				Operand op = new Operand(true);
				operands.add(op);
				
			} else {
				double db = Double.parseDouble(tokens2.get(0));
				
				Operand op = new Operand(db);
				operands.add(op);
				
			}
		}
		
	}
	
	
	public Function(ArrayList<String> tokens) {
		char ch = tokens.get(0).charAt(0);
		
		if (tokens.size() == 1) {
			if (Character.isDigit(tokens.get(0).charAt(0))) {
				operands.add(new Operand(Double.parseDouble(tokens.get(0))));
			}
			else {
				operands.add(new Operand(true));
			}
		} else {
			this.tokens = tokens;
			getPrio();
			setFunc();
		}

	}
	
	public void plugInX(double var) {
		
	}
	
	private boolean checkIfNegative(ArrayList<String> tokens, int index) {
		if (index == 0 || (CalculateFunction.isOperator(tokens.get(index - 1).charAt(0) ) && tokens.get(index - 1).equals("(")))  {
			return true;
		}
		return false;
	}
}
