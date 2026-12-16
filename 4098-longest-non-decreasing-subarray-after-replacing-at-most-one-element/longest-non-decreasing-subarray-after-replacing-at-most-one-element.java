class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] le = new int[n];
        int[] re = new int[n];
        for(int i = 0; i < n; i++) {
            le[i] = 1;
            if(i > 0 && nums[i] >= nums[i - 1]) {
                le[i] = le[i - 1] + 1;
            }
        }

        for(int j = n - 1; j >= 0; j--) {
            re[j] = 1;
            if(j < n - 1 && nums[j] <= nums[j + 1]) {
                re[j] = re[j + 1] + 1;
            }
        }
        int ans = 1;
        for(int i = 0; i < n; i++) {
            int l = (i > 0) ? le[i - 1] : 0;
            int r = (i < n - 1) ? re[i + 1] : 0;
            ans = Math.max(ans, Math.max(l + 1, r + 1));
            if(i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, l + 1 + r);
            }
        }
        return ans;
    }
}