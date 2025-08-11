
import java.util.ArrayList;
import java.util.Scanner;

public class AngMaxList {
    public static ArrayList<Integer> WindowAvg(int arr[],int n,int k)
    {
        ArrayList<Integer> res=new ArrayList<>();
        int sum=0;
        int start=0;
        for(int end=0;end<n;end++)
        {
            sum+=arr[end];
            if(end>=k-1)
            {
                res.add(sum/k);
                sum=sum-arr[start];
                start++;
            }
        } 
        return res;
    }
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        sc.close();
        ArrayList<Integer> l1=WindowAvg(arr,n,k);
        for(int l:l1)
        {
            System.out.println(l+" ");
        }
    }
}
