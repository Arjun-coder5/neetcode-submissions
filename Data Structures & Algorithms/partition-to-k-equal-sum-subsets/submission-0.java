
class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {

        int total = 0;

        for (int num : nums) {
            total += num;
        }

        if (total % k != 0) return false;

        int target = total / k;

        Arrays.sort(nums);

        if (nums[nums.length - 1] > target) return false;

        boolean[] used = new boolean[nums.length];

        return backtrack(nums, used, k, nums.length - 1, 0, target);
    }

    public boolean backtrack(int[] nums, boolean[] used,
                             int k, int start, int currSum, int target) {

        if (k == 1) return true;

        if (currSum == target) {
            return backtrack(nums, used, k - 1,
                             nums.length - 1, 0, target);
        }

        for (int i = start; i >= 0; i--) {

            if (used[i]) continue;

            if (currSum + nums[i] > target) continue;

            used[i] = true;

            if (backtrack(nums, used, k, i - 1,
                          currSum + nums[i], target)) {
                return true;
            }

            used[i] = false;

            if (currSum == 0) return false;

            while (i > 0 && nums[i] == nums[i - 1]) {
                i--;
            }
        }

        return false;
    }
}
