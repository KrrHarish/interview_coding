import java.util.Stack;

public class BalanceParnthess {
	
	public static void main(String[] args) {
		
		String str = "[{()}]]";
		
		if(areBalanced(str)) {
			System.out.println(str + " parentheses are balanced");
		}
		else {
			System.out.println(str + " parentheses are not balanced");
		}
	}
	
	
	public static boolean areBalanced(String str) {
		
		Stack<Character> stack = new Stack<>();
		
		for(char ch : str.toCharArray()) {
			
			if(ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			}
			else if(ch == ')' || ch == '}' || ch == ']') {
				if(stack.isEmpty() || !areMatching(stack.pop(), ch)) {
					return false;
				}
			}
		}
		
		return stack.isEmpty();	 
	}
	
	public static boolean areMatching(char open, char close) {
		
		return (open == '(' && close == ')') || (open == '{' && close == '}') || (open == '[' && close == ']');
		
	}

}
