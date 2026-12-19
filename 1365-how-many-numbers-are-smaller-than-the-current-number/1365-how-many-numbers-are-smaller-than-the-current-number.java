class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n= nums.length;
        int copy[] = nums.clone();
        Arrays.sort(nums);
        int ans[] = new int[n];

        for(int i=0 ; i<n; i++){
            int index = binaryserach(nums, copy[i], n);
            ans[i] = index;
        }
        return ans;

       
    }
    public int binaryserach(int[] arr, int target, int n) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}