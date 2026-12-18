// is Bipartite graph using DFS :
// ----------------------------------------------

// class Solution {
//     public boolean isBipartite(int[][] graph) {

//       int n = graph.length;

// List<List<Integer>> adj = new ArrayList<>();

// for (int i = 0; i < n; i++) {
//     adj.add(new ArrayList<>());

//     for (int j = 0; j < graph[i].length; j++) {
//         adj.get(i).add(graph[i][j]);
//     }
// }

//     int[] visited = new int[n];
//      for(int i=0;i<n;i++)
//      {
//         visited[i]=-1;
//      }

//     for(int i=0;i<n;i++)
//     {
//        if(visited[i]== -1)
//        {
//              if(dfs(adj,0,visited,i) == false)
//                return false;

//        }
//     }  

//   return true;

//     }



//    public boolean dfs(List<List<Integer>>adj , int color , int[] visited , int node)
//    {
//       visited[node]= color;

//       for(int nei : adj.get(node))
//       {
//                         if(visited[nei]== -1)
//                         {
//                                               if(color ==0)
//                                               {
//                                                      if(dfs(adj,1,visited,nei)==false)
//                                                   return false;
//                                               }
                                               
//                                                else
//                                                {
//                                                 if(dfs(adj,0,visited,nei)==false)
//                                                 return false;
//                                                }
                                                
//                         }

//                         else if(visited[nei] == color) {
//                             return false;
                            
//                         }
                        
//       }
//       return true;


//    }


// }