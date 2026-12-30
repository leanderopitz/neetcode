class Solution {
    public int[] replaceElements(int[] arr) {
        int tmp = arr[arr.length - 1];
        int tmp2 = 0;
        for (int i = arr.length - 1; i > -1; i--) {
            if (tmp >= arr[i]) {
                arr[i] = tmp;
            } else {
                tmp2 = arr[i];
                arr[i] = tmp;
                tmp = tmp2;
            }
        }
        arr[arr.length - 1] = -1;
        return arr;
    }
}