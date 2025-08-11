import java.util.*;
public class LongSubWithSame {
    public static void LongSubStringWithSame(String str,int k)
    {
        int maxlen=0;
        int maxfreq=0;
        int left=0;
        HashMap<Character,Integer> map1=new HashMap<>();
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            map1.put(ch,map1.getOrDefault(ch, 0)+1);
            maxfreq=Math.max(maxfreq,map1.get(ch));
            int wind=i-left+1;
            int letter=wind-maxfreq;
            if(letter>k)
            {
                    char leftChar=str.charAt(left);
                    map1.put(leftChar,map1.get(leftChar)-1);
                    left++;

            }
            maxlen=Math.max(maxlen,i-left+1);


        }
        System.out.println(maxlen);


    }
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    int k=sc.nextInt();
    str=str.toUpperCase();
    LongSubStringWithSame(str,k);
    sc.close();

    
 }   
}
