class Solution {
    public int[] searchRange(int[] arr, int target)
    {
        int low=0;
        int high=arr.length-1;
        int upper=-1;
        int lower=-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(arr[mid]==target)
            {
              low=mid+1;upper=mid;
            }
         else if(arr[mid]<target)
            {
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
           low=0;
         high=arr.length-1;
         while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(arr[mid]==target)
            {
                high=mid-1;lower=mid;
            }
             else if(arr[mid]>target)
            {
                high=mid-1;
            }
            else{
               low=mid+1;
            }
        }

        return new int[] {lower,upper};
       
    }
}

        
    