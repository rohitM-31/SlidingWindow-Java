import java.util.*;
public class AnagramWindowSize {
    public static  List<List<Integer>> AnagramSize(String s,String p)
    {
        ArrayList<List<Integer>> res=new ArrayList<>();
        if(s.length()<p.length())
        {
            return res;
        }
        int[] sCount=new int[26];
        int[] pCount=new int[26];
        for(char c:p.toCharArray())
        {
            pCount[c-'a']++;
        }
        for(int i=0;i<s.length();i++)
        {
            sCount[s.charAt(i)-'a']++;
            if(i>=p.length())
            {
                sCount[s.charAt(i-p.length())-'a']--;
            }
            if(Arrays.equals(sCount,pCount))
            {
                int start=i-p.length()+1;
                int end=i;
                res.add(Arrays.asList(start,end));
            }


        }
        return res;

    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
       String s="cbaebabacd";
       String p="abc";
    
       System.out.println(AnagramSize(s,p));
       sc.close();
}

}
