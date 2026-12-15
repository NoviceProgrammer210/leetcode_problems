public class maxSubarray {
    // Note the Current Problme i have no Idea so will be watching a code to create
    // a subarray

    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        // Time complexity O(n3) and space O(1)
        // for (int i = 0; i < nums.length; i++) {
        // for (int j = i; j < nums.length; j++) {
        // int sum = 0;
        // for (int j2 = i; j2 <= j; j2++) {
        // sum += nums[j2];
        // max = Math.max(max, sum);
        // }
        // }
        // }

        // // Time Complexity O(n2) AND space O(1)
        // for (int i = 0; i < nums.length; i++) {
        // int sum = 0;
        // for (int j = i; j < nums.length; j++) {
        // sum += nums[j];
        // max = Math.max(max, sum);
        // }
        // }

        // Time Complexity O(n) and Space Complexity O(1)
        int currentMax = nums[0];
        max = currentMax;
        for (int i = 1; i < nums.length; i++) {
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            max = Math.max(currentMax, max);
        }
        return max;
    }

    void main() {
        IO.println("The Max is " + maxSubArray(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 }));
    }
}
