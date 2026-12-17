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
          
          while(!queue.isEmpty()){
              int curr = queue.poll();

              if(visited[curr]){
                  continue;
              }

              visited[curr] = true;

              System.out.println(node);
              
              for(int nei : adj.get(curr)){
                  if(!visited[nei]){
                      queue.add(nei);
                  }
                  }
              }
          }
    
    }
    

