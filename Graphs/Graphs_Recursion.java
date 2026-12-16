package Graphs;

import java.util.List;

//graph dfs traversal using recursion for disconnected graphs

class Graphs_Recursion {

    public void dfs(int n, List<List<Integer>> adj) {

            boolean[] visited = new boolean[n];

            for(int i=0;i<n;i++){
                 if(!visited[i]){
                 	dfs(i, adj, visited);
                 }
                }
    }
    
    public void dfs(int node, List<List<Integer>> adj, boolean[] visited){
    
          visited[node]= true;
        
          
         for(int nei : adj.get(node))
         {
              if(!visited[nei])
                dfs(nei,adj,visited);
                  
         }
    
    }
    
  }

