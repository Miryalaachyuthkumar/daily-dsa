class Solution {
    public int sumOfGoodNumbers(int[] nums, int k) {
        int sum = 0;
        int n = nums.length;
        for(int i = 0;i<n;i++)
        { boolean l = false;
          boolean r = false;

            if(i-k >= 0)
            {
                 if(nums[i] > nums[i-k])
                 {
                    l = true;
                 }
            }
            else
            {
                l = true;
                //continue;
            }
           if(i+k < n)
           {
                if(nums[i] > nums[i+k])
                {
                    r = true;
                }
           }
           else
           {
             r = true;
             //continue;
           }

           if( l && r)
           {
              sum+=nums[i];
           }
        }
        return sum;
    }
}