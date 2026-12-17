package Graphs;

import java.util.List;
import java.util.Stack;

//graph dfs traversal using stack for disconnected graphs

public class Graphs_Stack_DFS {

    public void dfs(int n, List<List<Integer>> adj) {

            boolean[] visited = new boolean[n];

            for(int i=0;i<n;i++){
                 if(!visited[i]){
                 	dfs(i, adj, visited);
                 }
                }
    }
    
    public void dfs(int start, List<List<Integer>> adj, boolean[] visited) {

        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.pop();

            if (visited[node]) {
                continue;
            }

            visited[node] = true;

            System.out.println(node);

            for (int neighbour : adj.get(node)) {
                if (!visited[neighbour]) {
                    stack.push(neighbour);
                }
            }
        }
    }
    
}
