class Solution {
    public long maxProduct(int[] nums) {
        int a = 0, b = 0;
        int m1 = 100000;
        int m2 = -100000;
        for(int num : nums) {
            if(Math.abs(num) > Math.abs(a)) {
               b = a;
               a = num;
            } else if(Math.abs(num) > Math.abs(b)){
                b = num;
            }
        }
        return Math.max((long)a * b * m1, (long)a * b * m2);
    }
}