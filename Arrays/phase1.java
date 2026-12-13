import java.util.Arrays;

public class phase1 {

    public int mostWater(int[] height) {
        int indices = 0;
        int maxArea = 0;
        int maxHoldingWaterCapacity = 0;
        int left = 0, right = height.length - 1;

        // time complexity O(n2) and space O(1) since no extra memory is used
        // for (int i = 0; i < height.length; i++) {
        // for (int j = i + 1; j < height.length; j++) {
        // indices = j - i;
        // maxHoldingWaterCapacity = Math.min(height[i], height[j]);
        // maxArea = Math.max(maxArea, indices * maxHoldingWaterCapacity);
        // }
        // }

        // Time Complexity - O(n2) and Space Complextity - O(1)
        while (left < right) {
            indices = right - left;
            maxHoldingWaterCapacity = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, indices * maxHoldingWaterCapacity);
            if (height[left] < height[right])
                left++;
            else
                right--;
        }
        return maxArea;
    }

    public boolean validAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        char[] alphabet = new char[26];
        int i = 0;
        while (i < s.length()) {
            alphabet[s.charAt(i) - 'a']++;
            alphabet[t.charAt(i) - 'a']--;
            i++;
        }
        for (char c : alphabet) {
            if (c != 0)
                return false;
        }
        return true;
    }

    // revision needed on this problem ASAP
    public int[] threeSum(int[] arrays) {
        Arrays.sort(arrays);
        for (int i = 0; i < arrays.length; i++) {
            int j = i + 1, k = arrays.length;

        }
        return new int[] {};
    }

    void main() {
        IO.print("Valide anagram : " + validAnagram("racecar", "momo"));
        IO.println("Max Area Conatainer can hold : " + mostWater(new int[] { 1, 8, 6, 2, 5, 4, 8, 3, 7 }));
    }
}
