public class rotateArray {

    void reverse(int k, int[] nums, int i, int j) {
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    // Time Complexity O(n) and space Complecity O(1)
    public void rotate(int[] nums, int k) {
        if (nums.length == 0)
            return;
        k = k % nums.length;
        reverse(k, nums, 0, nums.length - 1);
        reverse(k, nums, 0, k - 1);
        reverse(k, nums, k, nums.length - 1);
        IO.println();

        for (int n : nums) {
            IO.println(n);
        }
    }

    void main() {
        rotate(new int[] { 1 }, 3);
    }
}
