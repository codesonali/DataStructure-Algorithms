class Solution {
    public int maximumGap(int[] nums) 
    {
        int n=nums.length;
        if(n<2)
            return 0;
        // for(int i=0;i<n;i++)
        // {
        //     for(int j=0;j<n-i-1;j++)
        //     {
        //         if(nums[j]>nums[j+1])
        //         {
        //             int temp=nums[j+1];
        //             nums[j+1]=nums[j];
        //             nums[j]=temp;
        //         }
        //     }
        // }
        Arrays.sort(nums);
        int max=Integer.MIN_VALUE;
        int diff=0;
        for(int i=0;i<n-1;i++)
        {
           diff=nums[i+1]-nums[i];
           max=Math.max(max,diff);
        }
        return max;
    }
}