class Solution {
    public int findCircleNum(int[][] isConnected) {
        
        int n = isConnected.length;
        int[] parent = new int[n];
        int provinces = n;

        for(int i=0; i<n; i++){
            parent[i] = i;
        }

        for(int i=0; i<n; i++){

            for(int j=i+1; j<n; j++){

                if(isConnected[i][j] == 1){
                    int u = i;
                    int v = j;

                    int parentU = find(parent,u);
                    int parentV = find(parent,v);

                    if(parentU != parentV){
                        parent[parentV] = parentU;
                        provinces--;
                    }
                }
            }
        }

        return provinces;
    }

    private int find(int[] parent, int node){

        if(parent[node] == node){
            return node;
        }

        return parent[node] = find(parent,parent[node]);
    }
}