public class MaxAvgSubarr {
    public static double MaxAvg(int nums[],int k)
    {
        int n=nums.length;
        double wind=0;
        for(int i=0;i<k;i++)
        {
            wind+=nums[i];
        }
        double avg=wind/k;
        for(int i=k;i<n;i++)
        {
            wind+=nums[i]-nums[i-k];
            avg=Math.max(wind/k,avg);
        }
        return avg;
    }
    public static void main(String[] args) {
          int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;
        System.out.println(MaxAvg(nums,k));
    }
}
