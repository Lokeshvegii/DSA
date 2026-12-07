class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        char[] ch = hamsters.toCharArray();

        for(int i = 0; i < n; i++) {
            if(ch[i] == 'H') {
                if(i > 0 && ch[i - 1] == 'B') continue;
                if(i + 1 < n && ch[i + 1] == '.') {
                    ch[i + 1] = 'B';
                    count++;
                } else if(i > 0  &&  ch[i - 1] == '.') {
                    ch[i - 1] = 'B';
                    count++;
                } else {
                    return -1;
                }
            }
        }
        return count;
    }
}