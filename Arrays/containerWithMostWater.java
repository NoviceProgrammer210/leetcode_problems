public class containerWithMostWater {

    public int mostWater(int[] height) {

        // Normal Approach
        int indices = 0, waterHoldingCapacity = 0, maxArea = 0;
        // for (int i = 0; i < height.length; i++) {
        // for (int j = 1; j < height.length; j++) {
        // indices = j - i;
        // waterHoldingCapacity = Math.min(height[i], height[j]);
        // maxArea = Math.max(maxArea, indices * waterHoldingCapacity);
        // }
        // }

        int left = 0, right = height.length - 1;
        while (left < right) {
            indices = Math.abs(left - right);
            waterHoldingCapacity = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, indices * waterHoldingCapacity);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        // Failed Successfully
        // int max = height[0], currentMaxHeight = 0;
        // int maxArea = 0;
        // int width = 0;
        // for (int i = 1; i < height.length; i++) {
        // if (height[i] > max) {
        // currentMaxHeight = i;
        // max = height[i] - 1;
        // }
        // }
        // for (int i = 0; i < height.length; i++) {
        // if (i == currentMaxHeight)
        // continue;
        // width = currentMaxHeight - i;
        // maxArea = Math.max(maxArea, height[width] * height[i]);
        // }
        return maxArea;
    }

    void main() {
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        System.out.println("Current Max Length is " + mostWater(height));
    }
}
