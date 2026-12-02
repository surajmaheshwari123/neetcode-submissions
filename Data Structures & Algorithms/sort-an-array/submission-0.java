
class Solution {

    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    public void mergeSort(int[] nums, int l, int r) {

        if (l < r) {

            int mid = l + (r - l) / 2;

            mergeSort(nums, l, mid);
            mergeSort(nums, mid + 1, r);

            merge(nums, l, mid, r);
        }
    }

    public void merge(int[] nums, int l, int mid, int r) {

        int[] arr2 = new int[r - l + 1];

        int i = l;
        int j = mid + 1;
        int k = 0;

        // Compare both halves
        while (i <= mid && j <= r) {

            if (nums[i] <= nums[j]) {
                arr2[k] = nums[i];
                i++;
            } else {
                arr2[k] = nums[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from left half
        while (i <= mid) {
            arr2[k] = nums[i];
            i++;
            k++;
        }

        // Copy remaining elements from right half
        while (j <= r) {
            arr2[k] = nums[j];
            j++;
            k++;
        }

        // Copy sorted elements back to original array
        for (int x = 0; x < arr2.length; x++) {
            nums[l + x] = arr2[x];
        }
    }
}
