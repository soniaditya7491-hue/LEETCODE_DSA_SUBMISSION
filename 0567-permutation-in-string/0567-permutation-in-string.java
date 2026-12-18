class Solution {
    public boolean checkInclusion(String s1, String s2)
   {
       if(s1.length()>s2.length())
       {
        return false;
       }
       char[] ch =s1.toCharArray();
       Arrays.sort(ch);
       s1=new String(ch);
       int right=0;
       int left=0;
       while(right<s2.length())
       {
          if(right-left+1 > s1.length())
          {
             left++;
          } 
          String subStr=s2.substring(left,right+1);
          char[] ch1=subStr.toCharArray();
          Arrays.sort(ch1);
          subStr=new String(ch1);
          if(subStr.equals(s1))
          {
            return true;
          }
           right++;
       }
        
       return false; 
    }
}