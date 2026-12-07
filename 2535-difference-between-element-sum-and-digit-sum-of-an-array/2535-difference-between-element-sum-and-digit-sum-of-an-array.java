class Solution {
    public int differenceOfSum(int[] nums) {
        int sum = 0;
        for(int x : nums)
        {
            sum+=x;
        }
        int dsum = 0;
        for(int i = 0;i<nums.length;i++)
        {
            int n = nums[i];
            while(n>0)
            {
                dsum+=n%10;
                n/=10;
            }
        }
        return Math.abs(sum-dsum);
    }
}