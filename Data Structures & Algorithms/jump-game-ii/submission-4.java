//implemented myself but chatgpt added memo
class Solution {

    int[] memo;

    public int jump(int[] nums) {
        memo = new int[nums.length];
        Arrays.fill(memo, -1);

        return dfs(nums, 0);
    }

    public int dfs(int[] nums, int idx) {

        if (idx == nums.length - 1) {
            return 0;
        }

        if (memo[idx] != -1) {
            return memo[idx];
        }

        int maxJump = nums[idx];
        int res = Integer.MAX_VALUE;

        for (int i = 1; i <= maxJump; i++) {
            if (idx + i < nums.length) {

                int r = dfs(nums, idx + i);

                if (r != Integer.MAX_VALUE) {
                    res = Math.min(res, r + 1);
                }
            }
        }

        memo[idx] = res;

        return res;
    }
}
