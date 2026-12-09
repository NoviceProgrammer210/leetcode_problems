import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class threeSum {

    public static List<List<Integer>> pointer(int[] nums) {
        List<List<Integer>> ll = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if(i>0 && nums[i]==nums[i-1]) continue;
            int j = i + 1, k = nums.length - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    ll.add(list);
                    j++;
                    k--;
                    while (j < k && nums[j] == nums[j - 1])
                        j++;
                    while (j < k && nums[k] == nums[k + 1])
                        k--;
                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }

            }
        }
        return ll;
    }

    // Worked But too Slow
    public static List<List<Integer>> threeLoops(int[] nums) {
        List<List<Integer>> ll = new ArrayList<>();
        int sum = 0;
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    sum = nums[i] + nums[j] + nums[k];
                    if (sum == 0) {
                        List<Integer> list = new ArrayList<>();
                        list.add(nums[i]);
                        list.add(nums[j]);
                        list.add(nums[k]);
                        if (!ll.contains(list)) {
                            ll.add(list);
                        }
                    }
                }
            }
        }
        return ll;
    }

    // Failed this one
    public static List<List<Integer>> bruteForce(int[] nums) {
        List<List<Integer>> ll = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int window = 3;
        int sum = 0;
        for (int i = 0; i < window; i++) {
            sum += nums[i];
        }
        if (sum == 0) {
            list.add(nums[0]);
            list.add(nums[0 + 1]);
            list.add(nums[0 + 2]);
            ll.add(list);
        }
        list.clear();
        sum = 0;
        for (int i = 1; i < nums.length - i; i++) {
            sum = (nums[i] + nums[i + 1] + nums[i + 2]) - nums[i];
            if (sum == 0) {
                list.add(nums[i]);
                list.add(nums[i + 1]);
                list.add(nums[i + 2]);
                ll.add(list);
                list.clear();
            }
            sum = 0;
        }

        return ll;
    }

    public static void main() {
        int[] nums = { -1, 0, 1, 2, -1, -4 };
        System.out.println("Three sum is :" + pointer(nums));
    }
}
