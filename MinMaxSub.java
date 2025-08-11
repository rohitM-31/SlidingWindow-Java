//This code finds the length of the smallest subarray with a sum greater than or equal to a given value k. 
// It uses a sliding window technique with two pointers (start and end). 
// The variable min tracks the sum of the current subarray. 
// As the window expands with end, if min exceeds or equals k, the start pointer is moved right to reduce the window size while maintaining the sum condition.
//  The minimum length of such subarrays is returned.


import java.util.*;
public class MinMaxSub {
    public static int MinSubArr(int n,int arr[],int k)
    {
        int start=0;
        int min=0;
        int len=Integer.MAX_VALUE;
        for(int end=0;end<arr.length;end++)
        {
          min+=arr[end];
          while(min>=k)
          {
            len=Math.min(len,end-start+1);
            min=min-arr[start];
            start++;

          }

        }
        return len==Integer.MAX_VALUE ?0 :len;
    }
    public static void main(String[] args) {
       int arr[]={2, 3, 1, 2, 4, 3};
       int k=7;
       int n=arr.length;
        System.out.println(MinSubArr(n,arr,k));
        
    }
}
