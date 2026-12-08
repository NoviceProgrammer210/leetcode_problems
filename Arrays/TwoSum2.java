import java.util.HashMap;

public class TwoSum2 {

    // REMEMBER TO CHECK IF ITS ONE INDEX
    public static int[] twoPointers(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        int sum = 0;
        while (left < right) {
            sum = numbers[left] + numbers[right];
            if (sum == target)
                return new int[] { left + 1, right + 1 };
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] {};
    }

    public static int[] hashMap(int[] numbers, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        int complement = 0;
        for (int i = 0; i < numbers.length; i++) {
            complement = target - numbers[i];
            if (hm.containsKey(complement)) {
                return new int[] { hm.get(complement) + 1, i + 1 };
            }
            hm.put(numbers[i], i);
        }
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5, 6, 7 };
        int target = 3;
        int[] ans = twoPointers(array, target);
        System.out.println("The Indexs are :");
        for (int i : ans) {
            System.out.println(i);
        }
    }
}
