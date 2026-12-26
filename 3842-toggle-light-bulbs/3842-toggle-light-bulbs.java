class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        boolean[] track = new boolean[101];
        for(int b : bulbs){
            track[b] = !track[b];
        }
        for(int i = 0;i<101;i++){
            if(track[i]){
                res.add(i);
            }
        }
        return res;
    }
}