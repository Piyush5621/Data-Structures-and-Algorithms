class Solution {
    public int minOperations(int[] nums) {
        int ans = 0;
        HashMap<Integer,List<Integer>> adjList = new HashMap<>();
        HashSet<Integer> vist = new HashSet<>();
        int n = nums.length;
        int s = 0;
        int e = n-1;

        while( s < e ){
            if( nums[s] != nums[e] ){
                adjList.computeIfAbsent(nums[s],k -> new ArrayList<>()).add(nums[e]);
                adjList.computeIfAbsent(nums[e], k-> new ArrayList<>()).add(nums[s]);
            }
            s++;
            e--;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for( int gr : adjList.keySet() ){
            if(vist.contains(gr)) continue;
            vist.add(gr);
            q.add(gr);

            int distEle = 0;

            while(!q.isEmpty() ){
                int curr = q.poll();
                distEle++;

                for( int next : adjList.get(curr)){
                    if(!vist.contains(next)){
                        q.add(next);
                        vist.add(next);
                    }
                }
            }
            ans += distEle - 1;
        }

        return ans;
    }
}