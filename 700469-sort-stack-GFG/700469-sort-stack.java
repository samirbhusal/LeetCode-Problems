class Solution {
    public void sortStack(Stack<Integer> st) {
        // code here
        List<Integer> reversed = new ArrayList<>(st);
        
        Collections.sort(reversed);
        
        st.clear();
        st.addAll(reversed);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna