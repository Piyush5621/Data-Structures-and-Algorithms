class Solution {
    int parent[];
    int rank[];

    int find( int x ){
        if( x == parent[x] ){
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    void union(int a,int b){
        int x_rep=find(a);
        int y_rep=find(b);

        if(rank[x_rep]<rank[y_rep]){
            parent[x_rep]=y_rep;
        }
        else if(rank[x_rep]> rank[y_rep]){
            parent[y_rep]=x_rep;
        }
        else{
            parent[y_rep]=x_rep;
            rank[x_rep]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for( int i =0 ; i< n; i++ ){
            parent[i] = i;
        }

        for( List<Integer> list :  pairs ){
            union(list.get(0) , list.get(1));
        }
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for( int i =0 ; i < n; i++ ){
            int root = find(i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(i);
        }
        StringBuilder ans = new StringBuilder(s);
        for( int key : map.keySet() ){
            List<Integer> indices = map.get(key);
            char ch[] = new char[indices.size()];
            int k = 0; 
            for( int i : indices ){
                ch[k++] = s.charAt(i);
            }
            Arrays.sort(ch);

            for( int j = 0; j  < indices.size(); j++ ){
                int idx = indices.get(j);
                ans.setCharAt(idx, ch[j]);
            }
        }

        return ans.toString();
    }
}