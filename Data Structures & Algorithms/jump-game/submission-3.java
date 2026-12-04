//read hints then implemented myself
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
