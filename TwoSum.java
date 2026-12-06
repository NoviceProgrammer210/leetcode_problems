import java.util.HashMap;

public class TwoSum {

    public static int[] optimalSolution(int nums[], int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int complement = 0;
        for (int i = 0; i < nums.length; i++) {
            complement = target - nums[i];
            if (hm.containsKey(complement)) {
                return new int[] { i, hm.get(complement) };
            }
            hm.put(nums[i], i);
        }
        return new int[] {};
    }

    public static int[] bruteForce(int nums[], int target) {
        int[] ans = new int[2];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (target == (nums[i] + nums[j])) {
                    ans[0] = i;
                    ans[1] = j;
                    return ans;
                }
            }
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 7 };
        int target = 9;
        int[] ans = optimalSolution(nums, target);
        for (int i : ans) {
            System.out.println(i);
        }
    }
}
