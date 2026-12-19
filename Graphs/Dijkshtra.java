// Dijkshtra algorithm :   
// -----------------------------------

// class Solution {

//     static int[] dijkstra(int V,
//         ArrayList<ArrayList<ArrayList<Integer>>> adj,
//         int S) {

//         // Step 1: Distance array
//         int[] dist = new int[V];
//         Arrays.fill(dist, Integer.MAX_VALUE);

//         dist[S] = 0;

//         // Step 2: Min Priority Queue
//         // {distance, node}
//         PriorityQueue<int[]> pq = new PriorityQueue<>(
//             (a, b) -> Integer.compare(a[0], b[0])
//         );

//         pq.add(new int[]{0, S});

//         // Step 3: Process nodes
//         while (!pq.isEmpty()) {

//             int[] curr = pq.poll();

//             int distance = curr[0];
//             int node = curr[1];

//             // Skip outdated entries
//             if (distance > dist[node]) {
//                 continue;
//             }

//             // Explore neighbours
//             for (ArrayList<Integer> edge : adj.get(node)) {

//                 int neighbour = edge.get(0);
//                 int weight = edge.get(1);

//                 // Relaxation
//                 if (distance + weight < dist[neighbour]) {

//                     dist[neighbour] = distance + weight;

//                     pq.add(new int[]{dist[neighbour], neighbour});
//                 }
//             }
//         }

//         return dist;
//     }
// }