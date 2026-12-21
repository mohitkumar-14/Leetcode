class Solution {
    public int conquer(int a[],int low,int mid,int high,int count)
    {
        int j=mid+1;
        int temp[]=new int[high-low+1];
        for(int i=low;i<=mid;i++)
        {
            while(j<=high && (long) a[i] > 2L*a[j])
            {
               j++;
            }
            count += j-(mid+1);
        }
        int i=low;
        j=mid+1;
        int k=0;
        while(i<=mid && j<=high)
        {
           if(a[i]<=a[j])
           {
            temp[k++]=a[i++];
           }
           else{
            temp[k++]=a[j++];
           }
        }
        while(i<=mid)
        {
          temp[k]=a[i];
            i++;
            k++;
        }
        while(j<=high)
        {
            temp[k]=a[j];
            j++;
            k++;
        }
        for(int x=low;x<=high;x++)
        {
            a[x]=temp[x-low];
        }
        return count;
    }
    public int divide(int arr[],int low,int high)
    {
        int count =0;
        if(low<high)
        {
            int mid=low+(high-low)/2;
            count+=divide(arr,low,mid);
            count+=divide(arr,mid+1,high);
            count+=conquer(arr,low,mid,high,0); 
        }
        return count;
    }
    public int reversePairs(int[] nums) {
        int n=nums.length;
        int count=0;
         return divide(nums,0,n-1);
    }
}