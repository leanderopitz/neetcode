class Solution {
    public int removeElement(int[] nums, int val) {
        int result = 0;
        int counter = 0;
        int i = 0;
        while (i < nums.length - counter) {
            if (nums[i] == val) {
                for (int j = i; j < nums.length - counter - 1; j++) {
                    int tmp = nums[j+1];
                    nums[j+1] = nums[j];
                    nums[j] = tmp;
                }
                counter++;
            } else {
                result++;
                i++;
            }
        }
        System.out.println(Arrays.toString(nums));
        return result;
    }
}