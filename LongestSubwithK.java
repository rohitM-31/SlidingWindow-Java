import java.util.*;
public class LongestSubwithK {
    public static int LongestK(String str,int k)
    {
        if(str.length()==0)
        {
            return -1;
        }
        int len=-1;
        int left=0;
        HashMap<Character,Integer> map1=new HashMap<>();
        for(int right=0;right<str.length();right++)
        {
            char c=str.charAt(right);
            map1.put(c,map1.getOrDefault(c, 0)+1);
            while(map1.size()>k)
            {
                char lChar=str.charAt(left);
                map1.put(lChar,map1.get(lChar)-1);
                if(map1.get(lChar)==0)
                {
                    map1.remove(lChar);
                }
                left++;
            }
            if(map1.size()==k)
            {
                len=Math.max(len,right-left+1);
            }



        }
        return len;



    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int k=sc.nextInt();
        int result=LongestK(str,k);
        System.out.println(result);
        sc.close();
    }
}
