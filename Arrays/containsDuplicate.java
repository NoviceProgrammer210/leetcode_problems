import java.util.Arrays;
import java.util.HashSet;

public class containsDuplicate {

    public static boolean optimalSolution(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!hs.add(nums[i]))
                return true;
        }
        return false;
    }

    public static boolean bruteForce(int[] nums) {
        Arrays.sort(nums);
        int l = 0, r = 1;
        while (l < r && r < nums.length) {
            if (nums[l] == nums[r])
                return true;
            l++;
            r++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 2 };
        System.out.println("The given contains Duplicate : " + optimalSolution(nums));
    }
}
