class Solution {
    public long subArrayRanges(int[] nums) {
        long res = 0;
        int n = nums.length;
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = 0;i<=n;i++){
            while(!st.isEmpty() && (i == n || nums[st.peek()] >= nums[i])){
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                int r = i;
                res -= (long) nums[mid] * (mid - l) * (r-mid);
            }
            st.push(i);
        } 
        st.clear();
        for(int i = 0;i<=n;i++){
            while(!st.isEmpty() && (i == n || nums[st.peek()] <= nums[i])){
                int mid = st.pop();
                int l = st.isEmpty() ? -1 : st.peek();
                int r = i;
                res += (long) nums[mid] * (mid - l) * (r-mid);
            }
            st.push(i);
        }
        return res;
    }
}