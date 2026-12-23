class Solution {
    public int lengthOfLongestSubstring(String s)
    {
        int maxLength=0;
        int right=0;
        int left=0;
        Map< Character,Integer>mp=new HashMap<>();
        while( right < s.length() )
        {
            // "pwwkew"
            char ch=s.charAt(right);
            mp.put(ch,mp.getOrDefault(ch,0)+1);

            // if (mp.size()!=right-left+1)
            // {
            //      char leftElement=s.charAt(left);
            //      mp.put(leftElement,mp.get(leftElement)-1);
            //      if(mp.get(leftElement)==0)
            //      {
            //         mp.remove(leftElement);
            //      }
            //      left++;
            //      continue;

            // }
              while (mp.size() < right - left + 1) {
                char leftElement = s.charAt(left);
                mp.put(leftElement, mp.get(leftElement) - 1);
                if (mp.get(leftElement) == 0) {
                    mp.remove(leftElement);
                }
                left++;
            }
           maxLength=Math.max(maxLength,right-left+1);
           right++;

        }
          return maxLength;
    }
}