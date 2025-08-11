// You are given an integer array nums consisting of n elements, and an integer k.

// Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation error less than 10-5 will be accepted.

 
public class MaximumAvgSum {
    public static void main(String[] args) {
        int arr[]={1,12,-5,-6,50,3};
        int k=1;
        int sumk=0;
        for(int i=0;i<k;i++)
        {
            sumk+=arr[i];
        }
        int max=sumk;
        for(int i=k;i<arr.length;i++)
        {
            sumk=sumk+arr[i]-arr[i-k];
            max=Math.max(sumk,max);
        }
        System.out.println((double)sumk/k);




        
    }
}
