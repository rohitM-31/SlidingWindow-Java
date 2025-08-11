// the window length is fixed to exactly k, 
// and you want to know the maximum number of 1s inside any such window.
public class MaxonesWithK {
    public static void main(String[] args) {
        int arr[]={1,1,0,1,1,1};
        int k=3;
        int count=0;
        for(int i=0;i<k;i++)
        {
            if(arr[i]==1)
            {
                count++;
            }
        }
        int maxCount=count;
        for(int i=k;i<arr.length;i++)
        {
            if(arr[i-k]==1)
            {
                count--;
            }
            if(arr[i]==k)
            {
                count++;
            }
            maxCount=Math.max(maxCount,count);
        }
        System.out.println(maxCount);

    }
}
