//from leetcode
//implemented myself after realizing that we need a visited array
class Solution {
    public boolean canReach(int[] arr, int start) {

        //first, we need a visited array to ensure that we dont enter a forevrr loop
        boolean[] visited = new boolean[arr.length];

        //second, start dfs from start position
        return dfs(arr, start, visited);
    }

    public boolean dfs(int[] arr, int start, boolean[] visited){

        if(start<0 || start>arr.length-1){
            return false;
        }

        if(arr[start]==0){
            return true;
        }

        if(visited[start]){
            return false;
        }

        visited[start] = true;

        //dfs forward and baclward
        return dfs(arr, start-arr[start], visited) || dfs(arr, start+arr[start], visited);
    }
}
