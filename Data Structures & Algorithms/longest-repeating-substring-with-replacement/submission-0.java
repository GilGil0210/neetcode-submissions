class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxFreq = 0;
        int maxLength = 0;
        for (int i = 0; i < s.length();i++){
            char c = s.charAt(i);
            if (map.containsKey(c)){
                map.put(c, map.get(c) + 1);
            }
            else{
                map.put(c, 1);
            }
            maxFreq = Math.max(maxFreq, map.get(c));
            while (i - left + 1 - maxFreq > k) {
                char removed = s.charAt(left);
                map.put(removed, map.get(removed) - 1);
                left++;
            }
            maxLength = Math.max(maxLength, i - left +
            1);
        }
        return maxLength;
    }
}
