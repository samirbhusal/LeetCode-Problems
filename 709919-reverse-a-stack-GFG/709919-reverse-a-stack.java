class Solution {
    public void reverseStack(Stack<Integer> st) {
        // code here
        if(st.isEmpty()){
            return;
        }
        
        List<Integer> reversed = new ArrayList<>(st);
        
        Collections.reverse(reversed);
        
        st.clear();
        st.addAll(reversed);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna