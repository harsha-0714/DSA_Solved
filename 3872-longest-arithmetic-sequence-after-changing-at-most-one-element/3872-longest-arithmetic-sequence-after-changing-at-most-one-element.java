class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];
        L[0] = 1;
        L[1] = 2;
        int maxLen = 2;
        for(int i = 2;i<n;i++){
            if(nums[i] - nums[i-1] == nums[i-1] - nums[i-2]){
                L[i] = L[i-1] + 1;
            }else{
                L[i]  =2;
            }
            maxLen = Math.max(maxLen , L[i]);
        }
        R[n-1] = 1;
        R[n-2] = 2;
        for(int i = n-3;i>=0;i--){
            if(nums[i+1] - nums[i] == nums[i+2] - nums[i+1]){
                R[i]= R[i+1] + 1;
            }else{
                R[i] = 2;
            }
        }
        for(int i = 0;i<n;i++){
            if(i > 0){
                maxLen = Math.max(maxLen , L[i-1] + 1);
            }
            if(i < n-1){
                maxLen = Math.max(maxLen , R[i+1] + 1);
            }
            if(i > 0 && i < n-1){
                int diff = nums[i+1] - nums[i-1];
                if(diff % 2 == 0){
                    int d = diff/2;
                    int left = (i >= 2 && nums[i-1] - nums[i-2] == d) ? L[i-1] : 1;
                    int right = (i <= n-3 && nums[i+2] - nums[i+1]==d) ? R[i+1] : 1;
                    maxLen = Math.max(maxLen , left + 1 + right);
                }
            }
        }
        return maxLen;
    }
}