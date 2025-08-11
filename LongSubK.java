import java.util.*;
public class LongSubK {
    public static int LongestSubStrK(String str)
    {
        int l=str.length();
        HashMap<Character,Integer> map1=new HashMap<>();
        int left=0;
        int len=0;
        for(int right=0;right<l;right++)
        {
            char c=str.charAt(right);
            map1.put(c,map1.getOrDefault(c,0 )+1);
            while(map1.size()>2)
            {
                char lchar=str.charAt(left);
                map1.put(lchar,map1.get(lchar)-1);
                if(map1.get(lchar)==0)
                {
                    map1.remove(lchar);
                }
                left++;
            }len=Math.max(len,right-left+1);


        }
        return len;


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
         int n=LongestSubStrK(str);
         System.out.println(n);
         sc.close();
        
    }
    
}
