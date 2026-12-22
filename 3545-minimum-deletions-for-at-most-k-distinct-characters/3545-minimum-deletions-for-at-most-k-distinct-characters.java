class Solution {
    public int minDeletion(String s, int k) {
        int res = 0;
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        List<Integer> cnt = new ArrayList<>();
        for(int f : freq){
            if(f > 0){
                cnt.add(f);
            }
        }
        Collections.sort(cnt);
        int d = cnt.size() - k;
        if(d <= 0) return 0;
        for(int i = 0;i<d;i++){
            res += cnt.get(i);
        }
        return res;
    }
}