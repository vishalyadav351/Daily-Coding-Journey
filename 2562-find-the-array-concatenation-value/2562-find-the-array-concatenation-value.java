class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        long ans = 0;

        while (left <= right) {
            if (left == right) {
                ans += nums[left];
            } else {
                long concat = nums[left] * (long) Math.pow(10, String.valueOf(nums[right]).length()) + nums[right];
                ans += concat;
            }

            left++;
            right--;
        }

        return ans;
    }
}