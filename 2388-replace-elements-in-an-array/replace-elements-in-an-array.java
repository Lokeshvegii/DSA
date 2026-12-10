class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        Map<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i < n; i++) {
            mp.put(nums[i], i);
        }
        for(int i = 0; i < m; i++) {
            int id = mp.get(operations[i][0]);
            nums[id] = operations[i][1];
            mp.remove(operations[i][0]);
            mp.put(operations[i][1], id);
        }
        return nums;
    }
}