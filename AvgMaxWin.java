// This Java program calculates the maximum average of all subarrays (windows) of size k in a given array using the sliding window technique. 
//It starts by computing the sum of the first window, then slides the window by one element at a time, updating the sum efficiently. The highest average found is printed.

// Test Case:
// Input:



// 6  
// 1 12 -5 -6 50 3  
// 4
// Output:


// 12
// Explanation:
// Maximum average of window size 4 is from the subarray [12, -5, -6, 50] → sum = 51 → average = 12.

import java.util.*;
class AvgMaxWin
{
    public static void WindowAvg(int arr[],int n,int k)
    {
        
        
        // int max=Integer.MIN_VALUE;
        // for(int i=0;i<n-k+1;i++)
        // {
        //     int sum=0;
        //     for(int j=i;j<i+k;j++)
        //     {
        //         sum+=arr[j];


        //     }
        //     int avg=(int)(sum/k);
        //     max=Math.max(avg,max);

            
        // }
        // System.out.println(max);
        int sum=0;
        int i=0;
        while(i<k)
        {
            sum+=arr[i];
            i++;
        }
        int maxAvg=sum/k;
        while(i<n)
        {
            sum =sum-arr[i-k]+arr[k];
            int currAvg=sum/k;
            maxAvg=Math.max(maxAvg,currAvg);
            i++;
        }
        System.out.println(maxAvg);
       


    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        sc.close();
        WindowAvg(arr,n,k);

    }
}