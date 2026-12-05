class Solution {
    public int characterReplacement(String s, int k)
     {
       int left =0;
       int maxfreq=0;
       int maxWindow=0;
       int[] freq=new int[26];
       for(int right=0;right<s.length();right++)
       {
         //updating maps
         freq[s.charAt(right)-'A']++;
         //chack maxFrequency
         maxfreq=Math.max(maxfreq,freq[s.charAt(right)-'A']);
         //calculating the window size;
         int windowSize=right-left+1;
         //changes required is always equal to the 
          //changeRequired=windowSize-maxFreq;
          if(windowSize-maxfreq>k)
          {
            freq[s.charAt(left)-'A']--;
            left++;
            windowSize--;
          }
          maxWindow=Math.max(maxWindow,windowSize);
       }
       return maxWindow;
      }
}