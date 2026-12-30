class Solution {
    public int[] getConcatenation(int[] nums) {
        int l = nums.length;
        int[] result = new int[l * 2];
        for (int i = 0; i < nums.length; i++) {
            result[i] = nums[i];
            result[i + l] = nums[i];
        }
        return result;
    }
}