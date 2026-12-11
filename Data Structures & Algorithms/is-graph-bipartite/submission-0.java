class Solution {
    private boolean bfsUtil(int start,int n,int[][] adjList,int[] color){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int adjNode:adjList[node]){
                if(color[adjNode] == -1){
                    color[adjNode] = 1 - color[node];
                    q.add(adjNode);
                }
                else if(color[adjNode]==color[node]){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int color[] = new int[graph.length];
        for(int i = 0; i<n; i++){
            color[i] = -1;
        }
        for(int i = 0; i <n ; i ++){
            if (color[i] == -1 && !bfsUtil(i,n, graph, color)) {
                return false;
            }
        }
        return true;
    }
}