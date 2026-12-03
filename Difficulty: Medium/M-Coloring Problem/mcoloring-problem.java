class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        // code here
        int V = adj.size();
        int[] color = new int[V];
        return solve(0, V , m , adj , color );
    }
    public boolean solve (int node , int V  , int m , ArrayList<ArrayList<Integer>> adj , int[] color){
        if(node== V){
            return true;
        }
        for(int c=1 ;c<=m;c++){
            if(isSafe(node , c , adj , color)){
                color[node]=c;
                if(solve(node+1 , V , m , adj , color)){
                    return true;
                }
                color[node]=0;
            }
        }
        return false;
    }
    private boolean isSafe(int node , int  c ,ArrayList<ArrayList<Integer>> adj , int[]color ){
        for(int neighbor:adj.get(node)){
            if(neighbor == node || color[neighbor]==c){
                return false;
            }
        }
        return true;
    }
}