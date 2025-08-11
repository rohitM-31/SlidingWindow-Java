public class Maxones {
    public static void main(String[] args) {
        int arr[]={1,1,0,1,1,1};
        int maxCount=0;
        int count=0;
        for(int num:arr)

            {
                if(num==1)
                {
                    count++;
                    maxCount=Math.max(count,maxCount);
                }
                else
                {
                    count=0;
                }


        }
        System.out.println(count);

    }
}
