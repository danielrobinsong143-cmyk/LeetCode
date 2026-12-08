class Solution {
    public int trap(int[] height) {
        // 1. Initialize pointers
        int left = 0;
        int right = height.length - 1;

        // 2. Initialize maximum heights
        int leftMax = 0;
        int rightMax = 0;

        // 3. Store total water
        int totalWater = 0;

        // 4. Traverse the array
        while (left < right) {

            // 5. Process smaller side
            if (height[left] <= height[right]) {

                // Update left maximum
                leftMax = Math.max(leftMax, height[left]);

                // Calculate water
                totalWater += leftMax - height[left];

                // Move left
                left++;

            } else {

                // Update right maximum
                rightMax = Math.max(rightMax, height[right]);

                // Calculate water
                totalWater += rightMax - height[right];

                // Move right
                right--;
            }
        }

        return totalWater;
    }
}