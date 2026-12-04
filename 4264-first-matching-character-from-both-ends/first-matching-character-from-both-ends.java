class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int j = 0;
        int n = s.length();
        while(i <= j) {
            j = n - i - 1;
            if(s.charAt(i) == s.charAt(j)) return i;
            i++;
        }
        return -1;
    }
}