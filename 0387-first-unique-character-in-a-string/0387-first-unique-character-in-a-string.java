class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            int count = map.getOrDefault(c,0)+1;
            map.put(c, count);
        } 

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            int count = map.getOrDefault(c,0);

            if(count == 1){
                return i;
            }
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna