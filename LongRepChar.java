// You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

// Return the length of the longest substring containing the same letter you can get after performing the above operations.

 

// Example 1:

// Input: s = "ABAB", k = 2
// Output: 4
// Explanation: Replace the two 'A's with two 'B's or vice versa.


public class LongRepChar {
    public static void main(String[] args) {
    String s="AABABBA";
    int k=1;
    int[] freq=new int[26];
    int left=0;
    int maxFreq=0;
    int maxWind=0;
    for(int right=0;right<s.length();right++)
    {
        freq[s.charAt(right)-'A']++;
        maxFreq=Math.max(maxFreq,freq[s.charAt(right)-'A']);
        int windLength=right-left+1;
        if(windLength-maxFreq>k)
        {
            freq[s.charAt(left)-'A']--;
            left++;

        }
        int windSize=right-left+1;
        maxWind=Math.max(maxWind,windSize);

    }
    System.out.println(maxWind);
        
    }
    
}
