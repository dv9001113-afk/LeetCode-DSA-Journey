
/*
 * LeetCode 1961. Check If String Is a Prefix of Array
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String str = "";

        for (int i = 0; i < words.length; i++) {
            str = str + words[i];

            if (str.equals(s)) {
                return true;
            }

            if (str.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
