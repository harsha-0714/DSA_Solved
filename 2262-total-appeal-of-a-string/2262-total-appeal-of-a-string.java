class Solution {
    public long appealSum(String s) {
        int[] freq = new int[26];
        Arrays.fill(freq,-1);
        int n = s.length();
        long res = 0;
        for(int i =0;i<n;i++){
            int c = s.charAt(i) - 'a';
            long st = i - freq[c];
            long e = n - i;
            res += st * e;
            freq[c] = i;
        }
        return res;
    }
}