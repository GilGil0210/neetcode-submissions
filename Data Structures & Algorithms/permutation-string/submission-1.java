class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> target = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();
        for (int i = 0 ; i < s1.length();i++){
            char c = s1.charAt(i);
            if (target.containsKey(c)){
                target.put(c, target.get(c) + 1);
            }else{
                target.put(c, 1);
            }
        }
        int left = 0;
        for (int right = 0; right < s2.length();right++){
            char c = s2.charAt(right);
            if (window.containsKey(c)) {
                window.put(c, window.get(c) + 1);
            } else {
                window.put(c, 1);
            }
            while(right - left + 1 >s1.length()){
                char removed = s2.charAt(left);
                window.put(removed, window.get(removed) - 
                1);
                if (window.get(removed) == 0) {
                    window.remove(removed);
                }
                left++;
            }
            if (target.equals(window)) {
                return true;
            }
        }
        return false;
    }
}
