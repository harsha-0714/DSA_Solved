class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int num : nums){
            sum += num;
        }
        long prefix = 0;
        long res = Integer.MAX_VALUE;
        int idx = 0;
        for(int i = 0;i<n-1;i++){
            prefix += nums[i];
            long suffix = sum - prefix;
            long val = Math.abs((prefix/(i+1)) - (suffix/(n-i-1)));
            if(val < res){
                idx = i;
                res = val;
            }
        }
        long last = Math.abs(sum/n);
        if(last < res){
            idx = n-1;
        }
        return idx;
    }
}