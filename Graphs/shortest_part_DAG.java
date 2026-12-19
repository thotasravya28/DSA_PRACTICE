// Shortest path in DAG :
// ------------------------------------------
// class Solution {

//     public void dfs(int node, ArrayList<ArrayList<int[]>> adj,
//                     boolean[] visited, Stack<Integer> st) {

//         visited[node] = true;

//         for (int[] edge : adj.get(node)) {

//             int neighbour = edge[0];

//             if (!visited[neighbour]) {
//                 dfs(neighbour, adj, visited, st);
//             }
//         }

//         st.push(node);
//     }

//     public int[] shortestPath(int V, int E, int[][] edges) {

//         // Step 1: Create weighted adjacency list
//         ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

//         for (int i = 0; i < V; i++) {
//             adj.add(new ArrayList<>());
//         }

//         for (int[] edge : edges) {
//             int u = edge[0];
//             int v = edge[1];
//             int wt = edge[2];

//             adj.get(u).add(new int[]{v, wt});
//         }

//         // Step 2: Topological Sort using DFS
//         boolean[] visited = new boolean[V];
//         Stack<Integer> st = new Stack<>();

//         for (int i = 0; i < V; i++) {
//             if (!visited[i]) {
//                 dfs(i, adj, visited, st);
//             }
//         }

//         // Step 3: Initialize distances
//         int[] dist = new int[V];
//         Arrays.fill(dist, Integer.MAX_VALUE);

//         dist[0] = 0;

//         // Step 4: Relax edges in topological order
//         while (!st.isEmpty()) {

//             int node = st.pop();

//             if (dist[node] != Integer.MAX_VALUE) {

//                 for (int[] edge : adj.get(node)) {

//                     int neighbour = edge[0];
//                     int weight = edge[1];

//                     if (dist[node] + weight < dist[neighbour]) {

//                         dist[neighbour] = dist[node] + weight;
//                     }
//                 }
//             }
//         }

//         // Step 5: Replace unreachable nodes with -1
//         for (int i = 0; i < V; i++) {
//             if (dist[i] == Integer.MAX_VALUE) {
//                 dist[i] = -1;
//             }
//         }

//         return dist;
//     }
// }