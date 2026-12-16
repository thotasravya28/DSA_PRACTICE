package Graphs;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Graphs_Queue_BFS {

    public void bfs(int n, List<List<Integer>> adj) {

            boolean[] visited = new boolean[n];

            for(int i=0;i<n;i++){
                 if(!visited[i]){
                 	bfs(i, adj, visited);
                 }
                }
    }
    
    public void bfs(int node, List<List<Integer>> adj, boolean[] visited){
    
          Queue<Integer> queue = new LinkedList<>();
          queue.add(node);
          visited[node] = true;
          
          while(!queue.isEmpty()){
              int curr = queue.poll();
              visited[curr] = true;
              
              for(int nei : adj.get(curr)){
                  if(!visited[nei]){
                      queue.add(nei);
                  }
                  }
              }
          }
    
    }
    

