// Repetition 10
class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map = new HashMap<>();
        if (s.length() != t.length()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            } else {
                map.put(s.charAt(i), 1);
            }
        }
        for (int i = 0; i < t.length(); i++) {
            if (map.containsKey(t.charAt(i))) {
                int counter = map.get(t.charAt(i)) - 1;
                if (counter == -1) {
                    return false;
                }
                map.put(t.charAt(i), counter);
            } else {
                return false;
            }
            
        }
        return true; 
    }
}
