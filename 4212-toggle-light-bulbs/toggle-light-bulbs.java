class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean Off[] = new boolean[101];

        for( int x : bulbs){
            Off[x] = !Off[x];
        }
       
        List<Integer> ans = new ArrayList<>();
        for( int i = 0; i <= 100; i++ ) if( Off[i] ) ans.add(i);
        return ans;
    }
}