class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i=0; i<nums.length; i++){
            sum+= nums[i];
        }
        long mini = Long.MAX_VALUE;
        long left_sum = 0;

        int ans =0;

        for(int i=0; i<nums.length-1; i++){
            left_sum += nums[i];
            long a = left_sum/(long)(i+1);

            long b = (sum-left_sum)/(long)(n-i-1);


            if(mini > Math.abs(a-b)){
                ans = i;
                mini = Math.abs(a-b);
            }
        }

        if(mini > (sum/(long)n)){
                ans = n-1;
                
            }
        return ans;
    }
}