// This Java program finds the first negative number in every contiguous subarray of size k in an array. 
// If a subarray doesn’t contain a negative number, it adds 0 to the result list instead.
import java.util.*;
public class NegNumSub {
    public static List<Integer> NegNumArr(int n,int arr[],int k)
    {
        ArrayList<Integer> l1=new ArrayList<>();
        for(int i=0;i<=n-k;i++)
        {
            boolean isFound=false;
            for(int j=i;j<i+k;j++)
            {
                if(arr[j]<0)
                {
                    l1.add(arr[j]);
                    isFound=true;
                    break;
                }

            }
            if(!isFound)
            {
                l1.add(0);
            }
        }
        return l1;

    }
    public static void main(String[] args) {
       	int arr[]={12, -1, -7, 8, -15, 30, 16, 28};
		int k=3;
        int n=arr.length;
        List<Integer> result=NegNumArr(n,arr,k);
        for(int l1:result)
        {
            System.out.println(l1+" ");
        }
        
        
    }
    
}

