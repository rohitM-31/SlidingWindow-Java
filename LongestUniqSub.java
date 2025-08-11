import java.util.HashSet;

public class LongestUniqSub {
    public static int LenOfSub(String s)
    {
        HashSet<Character> set1=new HashSet<>();
        int maxLen=0;
        int left=0;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            while (set1.contains(ch)) {
                set1.remove(s.charAt(left));
                left++;

                
            }
            set1.add(ch);
            maxLen=Math.max(maxLen,i-left+1);
        }
        return maxLen;

    }
   public static void main(String[] args) {
      String s = "abcabcbb";
      System.out.println(LenOfSub(s));
    
   } 
}
