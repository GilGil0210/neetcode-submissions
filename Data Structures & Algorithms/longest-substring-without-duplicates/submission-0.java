class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> seen = new HashSet<>();
        int countStart = 0;
        int realStart = 0;
        int maxLength = 0;
        while(realStart < s.length()){
            char c = s.charAt(realStart);
            while (seen.contains(c)) {
                seen.remove(s.charAt(countStart));
                countStart++;
            }
            int length = 0;
            seen.add(c);
            length = realStart - countStart + 1;
            if (length > maxLength){
                maxLength = length;
            }
            realStart++;
        }
        return maxLength;
    }
}
