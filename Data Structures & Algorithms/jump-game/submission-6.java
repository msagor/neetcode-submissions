//dp solution - read hints then implemented myself
//see the dfs solution below that i did myself (more intuitive)
class Solution {
    public boolean canJump(int[] nums) {

        //edge case
        if(nums.length==1){
            return true;
        }

        //edge case
        if(nums.length==2){
            if(nums[0]>0){
                return true;
            }else{
                return false;
            }
        }

        //create a DP
        int[] dp = new int[nums.length];

        //goalIndex starts from end of array
        int goalIndex = nums.length-1;

        for(int i=nums.length-2; i>=0; i--){
            //check from this inded i can reach the goal
            if(i + nums[i] >= goalIndex){
                //update goal to this index
                goalIndex = i;
            }
        }

        //if all goes well, 
        //goalIndex will end up at the begining of the array, which is index 0
        return goalIndex==0?true:false;
    }
}


/*

//dfs implemented by muself then chatgpt added memo
class Solution {
    Boolean[] memo;

    public boolean canJump(int[] nums) {
        memo = new Boolean[nums.length];
        return dfs(nums, 0);
    }

    public boolean dfs(int[] nums, int idx) {

        if(idx == nums.length-1){
            return true;
        }

        if(idx > nums.length-1){
            return false;
        }

        if(nums[idx] == 0){
            return false;
        }

        if(memo[idx] != null){
            return memo[idx];
        }

        for(int i=1; i<=nums[idx]; i++){
            boolean r = dfs(nums, idx+i);

            if(r){
                return memo[idx] = true;
            }
        }

        return memo[idx] = false;
    }
}
*/
