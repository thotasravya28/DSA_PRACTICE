// package Graphs;

// public class Cyclic_undirected_dfs {
    
// }


// class Solution {
//     public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
//         // Code here
        
//         int n = adj.size();
        
//         boolean[] visited = new boolean[n];
        
//         for(int i=0;i<n;i++){
//             if(!visited[i]){
//                 if (dfs(adj,visited,i,-1)) return true;
                
//             }
            
//         }
        
//         return false;
        
//     }
    
//     public boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int n, int parent){
        
//         visited[n]=true;
//         for(int nei:adj.get(n)){
//             if(!visited[nei]){
//                 if(dfs(adj,visited,nei, n)) return true;
//             }
            
//             else if(visited[nei] && nei!=parent){
//                 return true;
//             }
//         }
        
//         return false;
        
//     }
    
    
// }