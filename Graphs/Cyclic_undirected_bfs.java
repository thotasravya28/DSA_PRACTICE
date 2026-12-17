// package Graphs;

// public class Cyclic_undirected_bfs {
    
// }


// import java.util.*;

// class Solution {
//     record Pair<K, V>(K first, V second) {}
//     public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
//         // Code here
        
//         int n = adj.size();
        
//         boolean[] visited = new boolean[n];
        
//         for(int i=0;i<n;i++){
//             if(!visited[i]){
//                 if (bfs(adj,visited,i,-1)) return true;
                
//             }
            
//         }
        
//         return false;
        
//     }
    
//     public boolean bfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int n, int parent){
        
//         Queue<Pair<Integer,Integer>> q = new LinkedList<>();
        
//         q.offer(new Pair<>(n, parent));
        
//         visited[n]=true;
        
//         while(!q.isEmpty()){
            
//             Pair<Integer, Integer> p = q.poll();
            
//             for(int nei:adj.get(p.first())){
                
//                 if(!visited[nei]){
//                     q.offer(new Pair<>(nei,p.first()));
//                     visited[nei]=true;
//                 }
                
//                 else if (visited[nei] && p.second()!=nei){
//                     return true;
//                 }
//             }
            
            
//         }
    
//             return false;
            
//         }
        
        
        
        
//     }
    
    
