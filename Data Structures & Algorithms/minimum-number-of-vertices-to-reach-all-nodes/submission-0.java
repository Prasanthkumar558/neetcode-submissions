class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, int[][] edges) {

        int[] inDegree = new int[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            inDegree[v]++;
        }

        for(int i=0; i<n; i++){
            if(inDegree[i] == 0){
                ans.add(i);
            }
        }

        return ans;
    }
}
