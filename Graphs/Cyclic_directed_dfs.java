// Directed graph Cycle  using DFS :


// class Solution {

//     public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

//         int V = adj.size();

//         int[] visited = new int[V];
//         int[] pathVisited = new int[V];

//         for(int i = 0; i < V; i++) {

//             if(visited[i] == 0) {

//                 if(dfs(i, adj, visited, pathVisited))
//                     return true;
//             }
//         }

//         return false;
//     }

//     public boolean dfs(int node,
//                        ArrayList<ArrayList<Integer>> adj,
//                        int[] visited,
//                        int[] pathVisited) {

//         visited[node] = 1;
//         pathVisited[node] = 1;

//         for(int nei : adj.get(node)) {

//             if(visited[nei] == 0) {

//                 if(dfs(nei, adj, visited, pathVisited))
//                     return true;
//             }

//             else if(pathVisited[nei] == 1) {
//                 return true;
//             }
//         }

//         pathVisited[node] = 0;

//         return false;
//     }
// }