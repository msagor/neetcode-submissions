//implemented myself after watching the solution
//we run over the queue size every time to run thru diagonal entries


//re-implementation as test (original below)
//this time i used function BFS
//before calling BFS, make sure you take the current queue size and run BFS on that size
//and, each time you exhaust the queue, increment steps
class Solution {

    Queue<int[]> queue = new LinkedList<>();
    int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1,0}};

    int ROW = -1;
    int COL = -1;

    int fresh = 0;
    int steps = 0;

    public int orangesRotting(int[][] grid) {

        //first, init variables
        ROW = grid.length;
        COL = grid[0].length;
        int rotten = 0;

        //second, find indexes where all the rotten fruits are
        for(int i=0; i<ROW; i++){
            for(int j=0; j<COL; j++){
                if(grid[i][j]==1){
                    fresh++;
                }

                if(grid[i][j]==2){
                    queue.offer(new int[]{i, j});
                }
            }   
        }

        //third, from each rotten place we run BFS
        while(!queue.isEmpty() && fresh>0){

            //get the number of items in the current BFS level
            int size = queue.size();

            //process all items in the current level
            for(int i=0; i<size; i++){
                int[] item = queue.poll();
                BFS(item, grid);
            }

            //increment steps after processing the entire level
            steps++;
        }

        return fresh==0?steps:-1;
    }


    public void BFS(int[] item, int[][] grid){
        //gets the neighbors of item in each directions
        for(int[] dirs: directions){
            int rrr = item[0] + dirs[0];
            int ccc = item[1] + dirs[1];

            //mark them as rotten in the grid,
            //only if the pass the boundary check and not already rotten
            if(rrr>=0 && ccc>=0 && rrr<ROW && ccc<COL){
                if(grid[rrr][ccc]==1){
                    //mark as rotten
                    grid[rrr][ccc]=2;

                    //put the neighbors in the queue
                    queue.offer(new int[]{rrr, ccc});

                    //decrement fresh count
                    fresh --;
                }
            }
        }
    }

}

/*
//original impl (works)
class Solution {

    Queue<int[]> q = new LinkedList<>();

    int[][] directions = {{ -1, 0 }, { 0, -1 }, { 1, 0 }, { 0, 1 }};
    
    int ROW = -1;
    int COL = -1;

    public int orangesRotting(int[][] grid) {

        int steps = 0;
        int fresh = 0;

        ROW = grid.length;
        COL = grid[0].length;

        //first find all the slots banana is rotten
        for(int i=0; i<ROW; i++){
            for(int j=0; j<COL; j++){
                //count all fresh
                if (grid[i][j] == 1) {
                    fresh++;
                }

                if(grid[i][j]==2){
                    q.offer(new int[]{i, j});
                }
            }
        }

        //run thru the queue and add neightbors
        while(fresh>0 && !q.isEmpty()){

            int q_length = q.size();

            for(int i=0; i<q_length; i++){
                //poll from queue
                int[] item = q.poll();

                //get this items r and c
                int rr = item[0];
                int cc = item[1];

                //explore four directions
                for(int[] dir: directions){
                    int rrr = rr + dir[0];
                    int ccc = cc + dir [1];


                    //check if this neighbor indexes ia valid
                    if(rrr>=0 && ccc>=0 && rrr<ROW && ccc<COL && grid[rrr][ccc]==1){

                        //mark this neighbor rotten
                        grid[rrr][ccc]=2;

                        //add this neighbor to queue
                        q.offer(new int[]{rrr, ccc});

                        fresh--;
                    }
                }
            }
    
            steps++;

        }

        return fresh == 0 ? steps : -1;
    }
}

*/
