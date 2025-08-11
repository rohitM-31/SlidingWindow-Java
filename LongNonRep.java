import java.util.*;
public class LongNonRep {
    public static int LongestNon(String str)
    {
        HashMap<Character,Integer> map1=new HashMap<>();
        int left=0;
        int l=str.length();
        int len=Integer.MIN_VALUE;
        for(int right=0;right<l;right++)
        {
            char c=str.charAt(right);
            if(map1.containsKey(c))
            {
                left=Math.max(map1.get(c)+1,left);

            }
            map1.put(c,right);
            len=Math.max(len,right-left+1);

        }
        return len;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
       
        int result=LongestNon(str);
        System.out.println(result);
        sc.close();
        
    }
}
