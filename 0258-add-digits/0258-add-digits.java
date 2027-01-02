class Solution 
{
    public int addDigits(int num) 
    {
        int temp,sum=0 ;

        for(temp = num ; temp > 0; )
        {
            for(sum =0; temp>0 ; temp/=10)
            {
                sum = sum + (temp%10);
            }
            if(sum >= 10)
            temp = sum;
            else 
            break;
        }   
        return sum;
    }
}