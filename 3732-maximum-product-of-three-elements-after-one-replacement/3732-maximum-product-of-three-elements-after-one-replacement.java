class Solution {
    public long maxProduct(int[] nums) {
        long f = 0 , s = 0;
        for(int n : nums){
            long v = Math.abs((long)n);
            if(v > f){
                s = f;
                f = v;
            }else if(v > s){
                s = v;
            }
        }
        return f * s * 100000L;
    }
}