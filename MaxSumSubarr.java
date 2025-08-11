// To find the maximum sum of a subarray of size K, you can use the sliding window technique, which efficiently computes the result in linear time 
// 𝑂
// (
// 𝑛
// )
// O(n).
// Problem Statement:
// Given an array of integers and an integer K, find the maximum sum of any contiguous subarray of size K.
//  Sliding Window Approach:
// Maintain a window of size K.

// Slide the window across the array.

// At each step, subtract the element going out and add the new element coming in.
public class MaxSumSubarr {
    public static int maxSum(int arr[],int k)
    {
        int max=Integer.MIN_VALUE;
        int n=arr.length;
        // for(int i=0;i<=n-k;i++)
        // {
        //     int curr=0;
        //     for(int j=i;j<i+k;j++)
        //     {
        //         curr+=arr[j];


        //     }
        //     max=Math.max(curr,max);
        // }
        // return max;
        int sum=0;
        for(int i=0;i<k;i++)
        {
            sum+=arr[i];
        }
        int wind=sum;
        for(int i=k;i<n;i++)
        {
            wind+=arr[i]-arr[i-k];
            max=Math.max(wind,max);

        }
        return max;

    }
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSum(arr,k));
        
    }
}
