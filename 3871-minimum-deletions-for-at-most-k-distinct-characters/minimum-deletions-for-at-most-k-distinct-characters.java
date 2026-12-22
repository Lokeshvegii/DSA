class Solution {
    public int minDeletion(String s, int k) {
        Set<Character> se = new HashSet<>();

        for (char ch : s.toCharArray()) {
            se.add(ch);
        }

        if (se.size() <= k) {
            return 0;
        }

        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (char ch : se) {
            list.add(freq[ch - 'a']);
        }

        Collections.sort(list);

        int ans = 0;
        int remove = se.size() - k;

        for (int i = 0; i < remove; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}
