// Topological sort :  DFS 
// ----------------------------------------

// class Solution {

//     public ArrayList<Integer> topoSort(int V, ArrayList<ArrayList<Integer>> adj) {

//         boolean[] visited = new boolean[V];

//         Stack<Integer> stack = new Stack<>();

//         // Handle disconnected components
//         for (int i = 0; i < V; i++) {

//             if (!visited[i]) {
//                 dfs(i, adj, visited, stack);
//             }
//         }

//         ArrayList<Integer> result = new ArrayList<>();

//         while (!stack.isEmpty()) {
//             result.add(stack.pop());
//         }

//         return result;
//     }

//     private void dfs(int node,
//                      ArrayList<ArrayList<Integer>> adj,
//                      boolean[] visited,
//                      Stack<Integer> stack) {

//         visited[node] = true;

//         for (int neighbor : adj.get(node)) {

//             if (!visited[neighbor]) {
//                 dfs(neighbor, adj, visited, stack);
//             }
//         }

//         // Push after visiting all neighbors
//         stack.push(node);
//     }
// }