class Solution {

    Map<String, Integer> memo = new HashMap<>();

    public int findTargetSumWays(int[] nums, int target) {
        return dfs(nums, 0, 0, target);
    }

    // Returns the number of ways we can reach the target
    private int dfs(int[] nums, int i, int sum, int target) {

        // Index check: all numbers processed
        if (i >= nums.length) {
            if(sum == target){
                return 1;
            }else{
                return 0;
            }
        }

        // Memo check
        String key = i + "," + sum;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Choose positive
        int r1 = dfs(nums, i + 1, sum + nums[i], target);

        // Choose negative
        int r2 = dfs(nums, i + 1, sum + (- nums[i]), target);

        memo.put(key, r1 + r2);

        return r1 + r2;
    }
}