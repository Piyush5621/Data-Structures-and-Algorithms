class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean Off[] = new boolean[101];

        for( int x : bulbs){
            if(Off[x] == true ) Off[x] = false;
            else Off[x] = true; 
        }
        HashSet<Integer> set = new HashSet<>();
        for( int x : bulbs ){
            if( Off[x] ) set.add(x);
        }
        List<Integer> ans = new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
    }
}