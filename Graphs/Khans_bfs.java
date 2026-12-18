// Topological sort : BFS (Khans algorithm)

// BFS :
// -------------


// class Solution {

//     public ArrayList<Integer> topoSort(int V, ArrayList<ArrayList<Integer>> adj) {

//         int[] indegree = new int[V];

//         // Calculate indegree
//         for (int i = 0; i < V; i++) {

//             for (int neighbor : adj.get(i)) {
//                 indegree[neighbor]++;
//             }
//         }

//         Queue<Integer> queue = new LinkedList<>();

//         // Add nodes with indegree 0
//         for (int i = 0; i < V; i++) {

//             if (indegree[i] == 0) {
//                 queue.add(i);
//             }
//         }

//         ArrayList<Integer> result = new ArrayList<>();

//         // BFS - Kahn's Algorithm
//         while (!queue.isEmpty()) {

//             int node = queue.poll();

//             result.add(node);

//             for (int neighbor : adj.get(node)) {

//                 indegree[neighbor]--;

//                 if (indegree[neighbor] == 0) {
//                     queue.add(neighbor);
//                 }
//             }
//         }

//         return result;
//     }
// }