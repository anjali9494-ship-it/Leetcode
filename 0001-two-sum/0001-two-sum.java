class Solution
{
    public int[] twoSum(int[] nums, int target)
    {
        int sum = 0;
        int i=0,j;
        for( j =0; j< nums.length; j++)
        {
            for(i=j+1 ; i<nums.length ; i++)
            {
                sum= nums[j]+nums[i];
                if(sum==target)
                {
                    break;
                }
            }
            if(sum==target)
            {
                break;
            }
        }
        int arr[]= {j,i};
        return arr ;
    }
}