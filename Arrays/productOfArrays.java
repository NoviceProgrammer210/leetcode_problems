public class productOfArrays {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int left = 1, right = 1;
        // Time Complexity O(n2) Space Complexity O(n) stroing seperate Array
        // for (int i = 0; i < nums.length; i++) {
        // int mul = 1;
        // for (int j = 0; j < nums.length; j++) {
        // if (i == j)
        // continue;
        // mul *= nums[j];
        // }
        // ans[i] = mul;
        // }

        // Time Complexity O(n) and space O(1)
        for (int i = 0; i < nums.length; i++) {
            ans[i] = left;
            left *= nums[i];
        }

        for (int i = nums.length - 1; i >= 0; i--) {
            ans[i] *= right;
            right *= nums[i];
        }
        return ans;
    }

    void main() {
        int[] a = productExceptSelf(new int[] { 1, 2, 3, 4 });
        for (int i = 0; i < a.length; i++) {
            IO.println(a[i]);
        }
    }
}
