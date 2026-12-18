// package Graphs;

// public class RottenOranges {
    
// }

// class Solution {

//     int[] dr = {-1, 0, 1, 0};
//     int[] dc = {0, 1, 0, -1};

//     public int orangesRotting(int[][] grid) {
        
//         int n = grid.length;
//         int m = grid[0].length;
//         int f=0;
//         int time=0;
//         Queue<int[]> q = new LinkedList<>();
        
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 if(grid[i][j]==1){
//                     f++;
//                 }
//                 else if(grid[i][j]==2){
//                     q.offer(new int[]{i, j});
//                 }
//             }
//         }

//         while(!q.isEmpty() && f>0){

//             int size = q.size();

//             for (int i = 0; i < size; i++) {
//                 int[] curr = q.poll();
//                 int x = curr[0];
//                 int y = curr[1];

//                 for (int d = 0; d < 4; d++) {
//                     int nr = x + dr[d];
//                     int nc = y + dc[d];
//                     if(nr>=0 && nr<n && nc>=0 && nc<m){
//                         if(grid[nr][nc]==1){
//                             grid[nr][nc]=2;
//                             f--;
//                             q.offer(new int[]{nr, nc});
//                         }
//                     }
//                 }

//             }

//             time++;
//         }

//         if(f==0){
//             return time;
//         }
//         else{
//             return -1;
//         }

//     }
// }