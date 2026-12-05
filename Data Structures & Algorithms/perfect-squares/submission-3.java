//memo added by chatgpt

//i was using a path array to collect the squares along the way but that is not needed.
//our dfs need to return from this currSum how many more squares we needed
//when currSum reaches target that means we return 0, that means we dont need any more squares.
//but side the for loop, the fact that we are testing curr in thsi iteration means we are testing a new square, hence we add + 1 with r.
class Solution {

    int[][] memo;

    public int numSquares(int n) {

        //first, get the perfect squares
        //note that we populating from top to bottom
        //this allows for more efficient DP memo 
        List<Integer> squares = new ArrayList<>();
        for (int i = (int) Math.sqrt(n); i >= 1; i--) {
            squares.add(i * i);
        }

        memo = new int[squares.size()][n + 1];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(squares, 0, 0, n);
    }

    public int dfs(List<Integer> squares, int idx, int currSum, int target) {

        //currSum check
        if(currSum == target){
            return 0;
        }

        //currSum exceeds target
        if(currSum > target){
            return Integer.MAX_VALUE;
        }

        //index out of bound check
        if(idx == squares.size()){
            return Integer.MAX_VALUE;
        }

        //check memo
        if(memo[idx][currSum] != -1){
            return memo[idx][currSum]; //here
        }

        int res = Integer.MAX_VALUE;

        for(int i = idx; i < squares.size(); i++){

            int curr = squares.get(i);

            int r = dfs(squares, i, currSum + curr, target);

            if(r != Integer.MAX_VALUE){
                res = Math.min(res, 1 + r);
            }
        }

        //save result in memo
        memo[idx][currSum] = res; //here

        return res;
    }
}