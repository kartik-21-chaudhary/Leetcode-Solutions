class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double sum = 0;
        for(int i=0;i<nums.length;i++){
            int min = nums[i];
            int max = nums[i];
            for(int j=i;j<nums.length;j++){
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);
                sum += (double) max/min;
            }
        }
        return sum;
    }
}