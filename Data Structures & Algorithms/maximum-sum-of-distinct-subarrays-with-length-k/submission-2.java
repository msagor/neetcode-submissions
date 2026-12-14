//saw chatgpt solution first

//make sure to rememeber the steps
class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        long result = 0;

        Map<Integer, Integer> map = new HashMap<>();
        long sum = 0;
        int l =0;

        for(int r=0; r<nums.length; r++){
            //1. add the new value to the sum and map
            int num = nums[r];
            sum += num;
            map.merge(num, 1, Integer::sum);

            //2. keep window size to k
            if(r-l+1>k){
                //2.1 reduce sum
                sum -= nums[l];
                
                //2.2 decrement the oldest val
                map.merge(nums[l], -1, Integer::sum);

                //2.3 remove elements with count 0
                if (map.get(nums[l]) == 0) {
                    map.remove(nums[l]);
                }

                l++;
            }

            //3. check if window size and map size both equal k 
            if(r-l+1==k && map.size()==k){
                //get max sum
                result = Math.max(result, sum);
            }
        }

        return result;
    }
}
