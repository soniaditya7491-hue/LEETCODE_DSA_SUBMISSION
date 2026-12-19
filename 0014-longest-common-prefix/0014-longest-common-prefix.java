class Solution {
    public String longestCommonPrefix(String[] strs)
    {   
         int l= strs.length;
         Arrays.sort(strs);
         String ans="";
         String s=strs[0];
         String s1=strs[l-1];
         int i=0;
         int min=Math.min(s.length(),s1.length());
         while(i<min)
         {

            if(s.charAt(i)==s1.charAt(i))
            {
                ans+=s.charAt(i);
            }
            else{
                return ans;
            }
             i++;
         }
        return ans;
    }
}