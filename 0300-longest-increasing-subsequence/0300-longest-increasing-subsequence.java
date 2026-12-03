class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;

        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        int max = 1;

        for(int i = 1 ; i < n; i++){
            for(int j = 0; j < i; j++){
                if(nums[i] > nums[j]){
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
                max = Math.max(max, dp[i]);
            }
        }
        return max;

        /*int n = nums.length;
        int[][] dp = new int[n][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return fun(0, -1, nums, dp);*/
    }

    /*public int fun(int index, int prev, int[] nums, int[][] dp) {

        if (index == nums.length) {
            return 0;
        }

        if (dp[index][prev + 1] != -1) {
            return dp[index][prev + 1];
        }

        int take = 0;
        int skip = 0;

        if (prev == -1 || nums[index] > nums[prev]) {

            take = 1 + fun(index + 1, index, nums, dp);
            skip = fun(index + 1, prev, nums, dp);
        }
        else {
            skip = fun(index + 1, prev, nums, dp);
        }

        return dp[index][prev + 1] = Math.max(take, skip);
    }*/
}