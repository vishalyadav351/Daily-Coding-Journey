class Solution {
    public int minimizeArrayValue(int[] nums) {
        long left = 0;
        long right = 0;

        for (int num : nums) {
            right = Math.max(right, num);
        }

        while (left < right) {
            long mid = left + (right - left) / 2;

            if (canAchieve(nums, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    private boolean canAchieve(int[] nums, long max) {
        long sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            if (sum > max * (i + 1L)) {
                return false;
            }
        }

        return true;
    }
}