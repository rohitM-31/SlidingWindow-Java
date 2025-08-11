public class MaxConsecutiveOnesWithK {
    public static void main(String[] args) {
        int arr[]={1 ,1, 0, 1, 0, 1};
        int k=1;
        int left=0;
        int maxLen=0;
        int zeroC=0;
        for(int right=0;right<arr.length;right++)
        {
            if(arr[right]==0)
            {
                zeroC++;
            }
            while(zeroC>k)
            {

                if(arr[left]==0)
                {
                    zeroC--;
                }
                left++;
            }
            maxLen=Math.max(maxLen,right-left+1);

        }
        System.out.println(maxLen);

    }
}
