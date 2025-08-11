// This code finds the length of the longest substring without repeating characters. It uses a sliding window approach with two pointers: start and end. The map1 keeps track of the last index of each character. When a repeating character is encountered, the start pointer is moved to the right of its last occurrence. The length of the window (end - start + 1) is updated, and the maximum length is returned.

// Example:
// For the input "abcabcbb", the output is 3 ("abc").



import java.util.HashMap;
import java.util.Scanner;

public class LognestNonSub {
    public static int LengthOfLongSub(String str)
    {
        HashMap<Character,Integer> map1=new HashMap<>();
        int len=0;
        int start=0;
        for(int end=0;end<str.length();end++)
        {
            char curr=str.charAt(end);
            if(map1.containsKey(curr) &&map1.get(curr)>=start )
            {
                start=map1.get(curr)+1;
            }
            map1.put(curr,end);
            len=Math.max(len,end-start+1);
        }
        return len;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(LengthOfLongSub(str));
        sc.close();
    }
}
