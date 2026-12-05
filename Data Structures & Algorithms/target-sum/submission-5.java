class Solution {

    Integer[][] memo;
    int offset;

    public int findTargetSumWays(int[] nums, int target) {

        int total = 0;

        for (int num : nums) {
            total += num;
        }

        offset = total;
        memo = new Integer[nums.length][2 * total + 1];

        return dfs(nums, 0, 0, target);
    }

    // Returns the number of ways we can reach the target
    private int dfs(int[] nums, int i, int sum, int target) {

        // Index check: all numbers processed
        if (i >= nums.length) {
            return sum == target ? 1 : 0;
        }

        // Memo check
        if (memo[i][sum + offset] != null) {
            return memo[i][sum + offset];
        }

        // Choose positive
        int r1 = dfs(nums, i + 1, sum + (+nums[i]), target);

        // Choose negative
        int r2 = dfs(nums, i + 1, sum + (-nums[i]), target);

        memo[i][sum + offset] = r1 + r2;

        return memo[i][sum + offset];
    }
}