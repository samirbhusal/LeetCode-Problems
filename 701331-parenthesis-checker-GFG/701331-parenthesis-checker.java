class Solution {
    public boolean isBalanced(String s) {
        // code here
        if (s.length() % 2 != 0) return false;
        
        Stack<Character> stack = new Stack<>();
        
        for(char c : s.toCharArray()){
            if(c == '(' || c == '{' || c == '['){
                stack.push(c);
            } else if(c == ')' && !stack.isEmpty() && stack.peek() =='('){
                stack.pop();
            } else if(c == '}' && !stack.isEmpty() && stack.peek() =='{'){
                stack.pop();
            } else if(c == ']' && !stack.isEmpty() && stack.peek() =='['){
                stack.pop();
            } else {
                return false;
            }
        }
        
        return stack.isEmpty();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna