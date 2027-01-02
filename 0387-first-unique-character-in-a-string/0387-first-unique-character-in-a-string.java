class Solution {
    public int firstUniqChar(String s) {
        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean isUnique = true; // Resets on every outer iteration

            for (int j = 0; j < s.length(); j++) {
                if (i != j && ch == s.charAt(j)) {
                    isUnique = false;
                    break; // Stop checking as soon as a duplicate is found
                }
            }

            if (isUnique) {
                return i;
            }
        }
        return -1;
    }
}
