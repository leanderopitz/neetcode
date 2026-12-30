class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int length = 0;
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                length++;
            } else {
                result = Math.max(result, length);
                length = 0; 
            }
        }
        result = Math.max(result, length);
        return result;
    }
}